package Bind;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import AST.*;

public class FunctionEnvironment {

	private Map<String, AST.FunctionDeclaration> declarations;

	public static FunctionEnvironment base() {
		FunctionEnvironment environment = new FunctionEnvironment();

		environment.declarations.put(
			"lire",
			new AST.FunctionDeclaration(
				null,
				"lire",
				new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
				new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
				AST.StringType.get(),
				null));

		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s", AST.StringType.get()));
		environment.declarations.put(
			"écrire",
			new AST.FunctionDeclaration(
				null,
				"écrire",
				new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
				new AST.VariableDeclarationList(null, read_args),
				AST.VoidType.get(),
				null));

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
