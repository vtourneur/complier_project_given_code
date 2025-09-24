package Bind;

import java.util.Map;
import java.util.HashMap;

import Algo.AST;

public class VariableEnvironment {

	private Map<String, AST.VariableDeclaration> declarations;

	public VariableEnvironment() {
		declarations = new HashMap<String, AST.VariableDeclaration>();
	}

	public AST.VariableDeclaration get(String variable) {
		return declarations.get(variable);
	}

	public AST.VariableDeclaration put(AST.VariableDeclaration declaration) {
		return declarations.putIfAbsent(declaration.id, declaration);
	}
}
