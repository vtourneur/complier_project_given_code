package Bind;

import AST.*;

public class Binder extends Visitor<Void> {

	private Environment environment;
	private Binder previous;

	public static void bind(AST.Node n) throws AlgoError.Error {
		Binder binder = new Binder();
		binder.visit(n);
	}

	private static void bind(AST.Node n, Binder previous) throws AlgoError.Error {
		Binder binder = new Binder(previous);
		binder.visit(n);
	}

	private Binder() {
		this.environment = Environment.base();
	}

	private Binder(Binder previous) {
		this.environment = new Environment();
		this.previous = previous;
	}

	private AST.VariableDeclaration lookupVariable(AST.Variable variable) throws AlgoError.Error {
		AST.VariableDeclaration declaration = environment.getVariable(variable.id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupVariable(variable);
		} else {
			throw new Errors.UndeclaredVariable(variable);
		}
	}

	private AST.FunctionDeclaration lookupFunction(AST.FunctionCall function_call) throws AlgoError.Error {
		AST.FunctionDeclaration declaration = environment.getFunction(function_call.id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupFunction(function_call);
		} else {
			throw new Errors.UndeclaredFunction(function_call);
		}
	}

	@Override
	protected Void visit(AST.VariableDeclaration n) throws AlgoError.Error {
		if (environment.putVariable(n.id, n) != null) {
			throw new Errors.VariableRedeclarationInSameScope(n);
		}

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) throws AlgoError.Error {
		AST.VariableDeclaration declaration = lookupVariable(n);
		n.declaration = declaration;

		return null;
	}

	@Override
	protected Void visit(AST.FunctionCall n) throws AlgoError.Error {
		AST.FunctionDeclaration declaration = lookupFunction(n);
		n.declaration = declaration;

		for (AST.ExpressionNode arg : n.args) {
			visit(arg);
		}

		return null;
	}

	@Override
	protected Void visit(AST.IfThenElse n) throws AlgoError.Error {
		visit(n.cond);
		bind(n.if_code, this);
		bind(n.else_code, this);

		return null;
	}

	@Override
	protected Void visit(AST.While n) throws AlgoError.Error {
		visit(n.cond);
		bind(n.code, this);

		return null;
	}

	@Override
	protected Void visit(AST.For n) throws AlgoError.Error {
		visit(n.first);
		visit(n.last);
		visit(n.declaration);
		bind(n.code, this);

		return null;
	}
}
