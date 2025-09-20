package Bind;

import AST.*;

public class Binder extends Visitor<Void> {

	private Environment environment;
	private Binder previous;

	public static void bind(AST.Node n) throws Exception {
		Binder binder = new Binder();
		binder.visit(n);
	}

	private static void bind(AST.Node n, Binder previous) throws Exception {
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

	private AST.VariableDeclaration lookupVariable(String id) throws Exception {
		AST.VariableDeclaration declaration = environment.getVariable(id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupVariable(id);
		} else {
			throw new Exception("Variable " + id + " undeclared.");
		}
	}

	private AST.FunctionDeclaration lookupFunction(String id) throws Exception {
		AST.FunctionDeclaration declaration = environment.getFunction(id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookupFunction(id);
		} else {
			throw new Exception("Function " + id + " undeclared.");
		}
	}

	@Override
	protected Void visit(AST.VariableDeclaration n) throws Exception {
		if (environment.putVariable(n.id, n) != null) {
			throw new Exception("Redeclaration of variable " + n.id + " in the same scope.");
		}

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) throws Exception {
		AST.VariableDeclaration declaration = lookupVariable(n.id);
		n.declaration = declaration;

		return null;
	}

	@Override
	protected Void visit(AST.FunctionCall n) throws Exception {
		AST.FunctionDeclaration declaration = lookupFunction(n.id);
		n.declaration = declaration;

		for (AST.Node arg : n.args) {
			visit(arg);
		}

		return null;
	}

	@Override
	protected Void visit(AST.IfThenElse n) throws Exception {
		visit(n.cond);
		bind(n.if_code, this);
		bind(n.else_code, this);

		return null;
	}

	@Override
	protected Void visit(AST.While n) throws Exception {
		visit(n.cond);
		bind(n.code, this);

		return null;
	}

	@Override
	protected Void visit(AST.For n) throws Exception {
		visit(n.first);
		visit(n.last);
		visit(n.declaration);
		bind(n.code, this);

		return null;
	}
}
