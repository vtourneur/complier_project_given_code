package Bind;

import Algo.AST;
import Algo.Visitor;

public class Binder extends Visitor<Void> {

	private Environment<AST.VariableDeclaration> variables;
	private Environment<AST.FunctionDefinition> functions;

	public static void bind(AST.Node n) {
		Binder binder = new Binder();
		binder.visit(n);
	}

	private Binder() {
		this.variables = new Environment<AST.VariableDeclaration>();
		this.functions = new Environment<AST.FunctionDefinition>();
	}

	// TODO
}
