package Typecheck;

import Algo.AST;
import Algo.Visitor;

public class Typechecker extends Visitor<AST.Type> {

	public static void typecheck(AST.Node n) {
		Typechecker typechecker = new Typechecker();
		typechecker.visit(n);
	}

	private Typechecker() { }

	// TODO
}
