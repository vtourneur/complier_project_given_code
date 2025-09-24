package Bind;

import Algo.AST;
import Algo.Visitor;

public class Binder extends Visitor<Void> {

	private Environment<AST.VariableDeclaration> variables;
	private Environment<AST.FunctionDeclaration> functions;

	private AST.FunctionDeclaration current_function;

	private Binder previous;

	public static void bind(AST.Node n) throws AlgoError.LocationError {
		Binder binder = new Binder();
		binder.visit(n);
	}

	private void new_scope(AST.Node n) throws AlgoError.LocationError {
		Binder binder = new Binder(this);
		binder.visit(n);
	}

	private void new_scope(AST.Node n1, AST.Node n2) throws AlgoError.LocationError {
		Binder binder = new Binder(this);
		binder.visit(n1);
		binder.visit(n2);
	}

	private Binder() {
		this.variables = new Environment<AST.VariableDeclaration>();
		this.functions = new Environment<AST.FunctionDeclaration>();
	}

	private Binder(Binder previous) {
		this.variables = new Environment<AST.VariableDeclaration>();
		this.functions = previous.functions;
		this.previous = previous;
	}

	private AST.VariableDeclaration lookupVariable(AST.Variable variable) throws AlgoError.LocationError {
		AST.VariableDeclaration declaration = variables.get(variable.id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupVariable(variable);
		} else {
			throw new Errors.UndeclaredVariable(variable);
		}
	}

	private AST.FunctionDeclaration lookupFunction(AST.FunctionCall function_call) throws AlgoError.LocationError {
		AST.FunctionDeclaration declaration = functions.get(function_call.id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupFunction(function_call);
		} else {
			throw new Errors.UndeclaredFunction(function_call);
		}
	}

	@Override
	protected Void visit(AST.Algo n) throws AlgoError.LocationError {
		for (AST.FunctionDeclaration function : n.functions) {
			new_scope(function);
		}

		return null;
	}

	@Override
	protected Void visit(AST.FunctionDeclaration n) throws AlgoError.LocationError {
		visit(n.arguments);
		visit(n.lexicon);

		if (functions.put(n.id, n) != null) {
			throw new Errors.FunctionRedeclaration(n);
		}

		current_function = n;
		visit(n.code);

		return null;
	}


	@Override
	protected Void visit(AST.VariableDeclaration n) throws AlgoError.LocationError {
		if (variables.put(n.id, n) != null) {
			throw new Errors.VariableRedeclarationInSameScope(n);
		}

		n.temp = current_function.tempVarBuilder.next();

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) throws AlgoError.LocationError {
		AST.VariableDeclaration declaration = lookupVariable(n);
		n.declaration = declaration;

		return null;
	}

	@Override
	protected Void visit(AST.FunctionCall n) throws AlgoError.LocationError {
		AST.FunctionDeclaration declaration = lookupFunction(n);
		n.declaration = declaration;

		for (AST.ExpressionNode arg : n.args) {
			visit(arg);
		}

		return null;
	}

	@Override
	protected Void visit(AST.IfThenElse n) throws AlgoError.LocationError {
		visit(n.cond);
		new_scope(n.if_code);
		new_scope(n.else_code);

		return null;
	}

	@Override
	protected Void visit(AST.While n) throws AlgoError.LocationError {
		visit(n.cond);
		new_scope(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.For n) throws AlgoError.LocationError {
		visit(n.first);
		visit(n.last);
		new_scope(n.declaration, n.code);

		return null;
	}

	@Override
	protected Void visit(AST.Return n) throws AlgoError.LocationError {
		n.function = current_function;

		if (current_function.return_type == AST.VoidType.get()) {
			throw new Errors.ReturnInVoidFunction(n);
		}

		visit(n.value);

		return null;
	}
}
