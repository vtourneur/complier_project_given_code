package Library;

import java.util.ArrayList;
import java.util.List;

import AST.AST;

public class JavaPrimitive {

	private static AST.FunctionDeclaration lire() {
		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaPrimitive(null, "return System.console().readLine()"));

		return new AST.FunctionDeclaration(
			null,
			"lire",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			AST.StringType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration lire = lire();

	private static AST.FunctionDeclaration écrire() {
		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s", AST.StringType.get()));

		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaPrimitive(null, "System.out.println(s)"));

		return new AST.FunctionDeclaration(
			null,
			"écrire",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, read_args),
			AST.VoidType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration écrire = écrire();

	private static List<AST.FunctionDeclaration> functions() {
		List<AST.FunctionDeclaration> functions = new ArrayList<AST.FunctionDeclaration>();
		functions.add(lire);
		functions.add(écrire);

		return functions;
	}

	public final static List<AST.FunctionDeclaration> functions = functions();
}
