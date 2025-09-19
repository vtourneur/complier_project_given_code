package Print;

import java.util.Map.*;

import AST.*;
import AST.AST.Node;

public class Printer extends Visitor<String> {

	private int indent;

	private static final int step = 2;

	public static String print(AST.Node node) {
		Printer printer = new Printer(0);
		return printer.visit(node);
	}

	private String indent(AST.Node node) {
		Printer printer = new Printer(indent + 1);
		return printer.visit(node);
	}

	private Printer(int indent) {
		this.indent = indent;
	}

	private String spaces() {
		return " ".repeat(indent * step);
	}

	private String step() {
		return " ".repeat(step);
	}

	@Override
	protected String visit(AST.Algo n) {
		return "lexique\n" + step() + spaces() + indent(n.declarations) + "\n" +
			spaces() + "flex\n" +
			visit(n.function);
	}

	@Override
	protected String visit(AST.DeclarationList n) {
		String text = "";

		boolean first = true;
		for (AST.Node declaration : n.declarations) {
			if (!first) {
				text += ", ";
			}
			text += visit(declaration);

			first = false;
		}
		
		return text;
	}

	@Override
	protected String visit(AST.Declaration n) {
		return n.id + " : " + visit(n.type);
	}

	@Override
	protected String visit(AST.Function n) {
		String s1 = spaces() + "fonction " + n.id + "(" + visit(n.declarations) + ")";

		String s2 = "";
		if (n.return_type != null) {
			s2 = " : " + visit(n.return_type);
		}

		return s1 + s2 + "\n" + spaces() + "début\n" + indent(n.code) + "fin";
	}

	@Override
	protected String visit(AST.IntegerType n) {
		return "entier";
	}

	@Override
	protected String visit(AST.BooleanType n) {
		return "booléen";
	}

	@Override
	protected String visit(AST.StringType n) {
		return "chaîne";
	}

	@Override
	protected String visit(AST.Code n) {
		String text = "";
		for (AST.Node stat : n.statements) {
			text += spaces() + visit(stat) + "\n";
		}
		return text;
	}

	@Override
	protected String visit(AST.ExpressionStatement n) {
		return visit(n.expr);
	}

	@Override
	protected String visit(AST.IfThenElse n) {
		return "si " + visit(n.cond) + " alors\n" +
			indent(n.if_code) +
			spaces() + "sinon\n" +
			indent(n.else_code) +
			spaces() + "fsi";
	}

	@Override
	protected String visit(AST.While n) {
		return "tant que " + visit(n.cond) + " faire\n" +
			indent(n.code) +
			spaces() + "ftq";
	}

	@Override
	protected String visit(AST.For n) {
		return "pour " + n.declaration.id + " de " + visit(n.first) + " à " + visit(n.last) + " faire\n" +
			indent(n.code) +
			spaces() + "fpour";
	}

	@Override
	protected String visit(AST.Assign n) {
		return n.id + " ← " + visit(n.value);
	}

	@Override
	protected String visit(AST.Return n) {
		return "retourne " + visit(n.value);
	}

	@Override
	protected String visit(AST.UPlus n) {
		return "+(" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.UMinus n) {
		return "-(" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.Add n) {
		return "(" + visit(n.left) + " + " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Sub n) {
		return "(" + visit(n.left) + " - " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Mult n) {
		return "(" + visit(n.left) + " * " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Div n) {
		return "(" + visit(n.left) + " / " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Sup n) {
		return "(" + visit(n.left) + " > " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.SupEq n) {
		return "(" + visit(n.left) + " ≥ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Inf n) {
		return "(" + visit(n.left) + " < " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.InfEq n) {
		return "(" + visit(n.left) + " ≤ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Equal n) {
		return "(" + visit(n.left) + " = " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.NotEqual n) {
		return "(" + visit(n.left) + " ≠ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.And n) {
		return "(" + visit(n.left) + " et " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Or n) {
		return "(" + visit(n.left) + " ou " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Not n) {
		return "non (" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.Variable n) {
		return n.id;
	}

	@Override
	protected String visit(AST.FunCall n) {
		String text = n.id + "(";

		boolean first = true;
		for (AST.Node arg : n.args) {
			if (!first) {
				text += ", ";
			}
			text += visit(arg);

			first = false;
		}
		
		return text + ")";
	}

	@Override
	protected String visit(AST.IntegerLiteral n) {
		return n.value.toString();
	}

	@Override
	protected String visit(AST.StringLiteral n) {
		return "\"" + n.value + "\"";
	}
}
