package Library;

import java.util.ArrayList;
import java.util.List;

import Algo.AST;

public class Core {

	private static AST.FunctionDeclaration lire() {
		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaCode(null, "return System.console().readLine()"));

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
		code.add(new AST.JavaCode(null, "System.out.println(s)"));

		return new AST.FunctionDeclaration(
			null,
			"écrire",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, read_args),
			AST.VoidType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration écrire = écrire();

	private static AST.FunctionDeclaration concat() {
		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s1", AST.StringType.get()));
		read_args.add(new AST.VariableDeclaration(null, "s2", AST.StringType.get()));

		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaCode(null, "return s1 + s2"));

		return new AST.FunctionDeclaration(
			null,
			"concat",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, read_args),
			AST.StringType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration concat = concat();

	private static AST.FunctionDeclaration longueur() {
		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s", AST.StringType.get()));

		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaCode(null, "return s.length()"));

		return new AST.FunctionDeclaration(
			null,
			"longueur",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, read_args),
			AST.IntegerType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration longueur = longueur();

	private static AST.FunctionDeclaration sousChaîne() {
		List<AST.VariableDeclaration> read_args = new ArrayList<AST.VariableDeclaration>();
		read_args.add(new AST.VariableDeclaration(null, "s", AST.StringType.get()));
		read_args.add(new AST.VariableDeclaration(null, "i", AST.IntegerType.get()));
		read_args.add(new AST.VariableDeclaration(null, "l", AST.IntegerType.get()));

		List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
		code.add(new AST.JavaCode(null, "return s.substring(i - 1, (i + l) - 1)"));

		return new AST.FunctionDeclaration(
			null,
			"sousChaîne",
			new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>()),
			new AST.VariableDeclarationList(null, read_args),
			AST.StringType.get(),
			new AST.Code(null, code));
	}

	public final static AST.FunctionDeclaration sousChaîne = sousChaîne();

	private static List<AST.FunctionDeclaration> functions() {
		List<AST.FunctionDeclaration> functions = new ArrayList<AST.FunctionDeclaration>();
		functions.add(lire);
		functions.add(écrire);
		functions.add(concat);
		functions.add(longueur);
		functions.add(sousChaîne);

		return functions;
	}

	public final static List<AST.FunctionDeclaration> functions = functions();
}
