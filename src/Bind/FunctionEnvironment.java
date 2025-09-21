package Bind;

import java.util.Map;
import java.util.HashMap;

import AST.AST;

public class FunctionEnvironment {

	private Map<String, AST.FunctionDeclaration> declarations;

	public static FunctionEnvironment base() {
		FunctionEnvironment environment = new FunctionEnvironment();

		for (AST.FunctionDeclaration function : Library.JavaPrimitive.functions) {
			environment.put(function);
		}

		return environment;
	}

	public FunctionEnvironment() {
		declarations = new HashMap<String, AST.FunctionDeclaration>();
	}

	public AST.FunctionDeclaration get(String function) {
		return declarations.get(function);
	}

	public AST.FunctionDeclaration put(AST.FunctionDeclaration declaration) {
		return declarations.put(declaration.id, declaration);
	}
}
