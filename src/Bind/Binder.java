package Bind;

import java.util.HashMap;
import java.util.Map;

import AST.*;

public class Binder extends VoidVisitor {

	private Map<String, AST.Declaration> declarations;
	private Binder previous;

	public static void bind(AST.Node n) throws Exception {
		Binder binder = new Binder(null);
		binder.visit(n);
	}

	private static void bind(AST.Node n, Binder previous) throws Exception {
		Binder binder = new Binder(previous);
		binder.visit(n);
	}

	private Binder(Binder previous) {
		this.declarations = new HashMap<String, AST.Declaration>();
		this.previous = previous;
	}

	private AST.Declaration lookup(String id) throws Exception {
		AST.Declaration declaration = declarations.get(id);

		if (declaration != null) {
			return declaration;
		} else if (previous != null) {
			return previous.lookup(id);
		} else {
			throw new Exception("Variable " + id + " undeclared.");
		}
	}

	@Override
	protected Void visit(AST.Declaration n) throws Exception {
		if (declarations.putIfAbsent(n.id, n) != null) {
			throw new Exception("Redeclaration of variable " + n.id + " in the same scope.");
		}

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) throws Exception {
		AST.Declaration declaration = lookup(n.id);
		n.declaration = declaration;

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
