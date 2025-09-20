package Bind;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import AST.*;

public class Environment {

	private Map<String, AST.VariableDeclaration> variable_declarations;
	private Map<String, AST.FunctionDeclaration> function_declarations;

	public static Environment base() {
		Environment env = new Environment();

		env.function_declarations.put(
			"lire",
			new AST.FunctionDeclaration(
				null,
				"lire",
				new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
				AST.StringType.get(),
				null));

		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s", AST.StringType.get()));
		env.function_declarations.put(
			"écrire",
			new AST.FunctionDeclaration(
				null,
				"écrire",
				new AST.VariableDeclarationList(null, read_args),
				AST.VoidType.get(),
				null));

		return env;
	}

	public Environment() {
		variable_declarations = new HashMap<String, AST.VariableDeclaration>();
		function_declarations = new HashMap<String, AST.FunctionDeclaration>();
	}

	public AST.VariableDeclaration getVariable(String variable) {
		return variable_declarations.get(variable);
	}

	public AST.VariableDeclaration putVariable(String variable, AST.VariableDeclaration declaration) {
		return variable_declarations.putIfAbsent(variable, declaration);
	}

	public AST.FunctionDeclaration getFunction(String function) {
		return function_declarations.get(function);
	}
}
