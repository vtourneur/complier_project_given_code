package Print;

import Algo.AST;
import Algo.Visitor;

public class AlgoPrinter extends Visitor<String> {

	private int indent;
	private boolean show_bindings;

	private static final int step = 2;

	public AlgoPrinter() {
		this.indent = 0;
		this.show_bindings = false;
	}

	private AlgoPrinter(boolean show_bindings) {
		this.indent = 0;
		this.show_bindings = show_bindings;
	}

	private AlgoPrinter(int indent, boolean show_bindings) {
		this.indent = indent;
		this.show_bindings = show_bindings;
	}

	public static AlgoPrinter withBindings() {
		return new AlgoPrinter(true);
	}

	protected String indent(AST.Node node) throws AlgoError.LocationError {
		AlgoPrinter printer = new AlgoPrinter(indent + step, show_bindings);
		return printer.visit(node);
	}

	public String print(AST.Node node) throws AlgoError.LocationError {
		return visit(node);
	}

	protected String spaces() {
		return " ".repeat(indent * step);
	}

	protected String step() {
		return " ".repeat(step);
	}

	@Override
	protected String visit(AST.Algo n) throws AlgoError.LocationError {
		String text = "";
		for (AST.FunctionDeclaration function : n.functions) {
			text += visit(function);
		}

		return text;
	}

	@Override
	protected String visit(AST.VariableDeclarationList n) throws AlgoError.LocationError {
		String text = "";

		boolean first = true;
		for (AST.VariableDeclaration declaration : n.declarations) {
			if (!first) {
				text += ", ";
			}
			text += visit(declaration);

			first = false;
		}
		
		return text;
	}

	@Override
	protected String visit(AST.VariableDeclaration n) throws AlgoError.LocationError {
		String text = n.id;
		if (show_bindings) {
			text += "@" + n.hashCode();
		}
		text += " : " + visit(n.type);

		return text;
	}

	@Override
	protected String visit(AST.FunctionDeclaration n) throws AlgoError.LocationError {
		String text = "";
		if (n.lexicon.declarations.size() != 0) {
			text += spaces() + "lexique\n" + spaces() + step() + visit(n.lexicon) + "\n";
		}

		text += spaces() + "fonction " + n.id;
		if (show_bindings) {
			text += "@" + n.hashCode();
		}
		text += "(" + visit(n.arguments) + ")" + " : " + visit(n.return_type)
			+ "\n" + spaces() + "début\n" + indent(n.code) + spaces() + "fin\n";

		return text;
	}

	@Override
	protected String visit(AST.BooleanType n) {
		return "booléen";
	}

	@Override
	protected String visit(AST.IntegerType n) {
		return "entier";
	}

	@Override
	protected String visit(AST.FloatType n) {
		return "réel";
	}

	@Override
	protected String visit(AST.Code n) throws AlgoError.LocationError {
		String text = "";
		for (AST.StatementNode stat : n.statements) {
			text += spaces() + visit(stat) + "\n";
		}
		return text;
	}

	@Override
	protected String visit(AST.ExpressionStatement n) throws AlgoError.LocationError {
		return visit(n.expression);
	}

	@Override
	protected String visit(AST.IfThenElse n) throws AlgoError.LocationError {
		return "si " + visit(n.cond) + " alors\n" +
			indent(n.if_code) +
			spaces() + "sinon\n" +
			indent(n.else_code) +
			spaces() + "fsi";
	}

	@Override
	protected String visit(AST.While n) throws AlgoError.LocationError {
		return "tant que " + visit(n.cond) + " faire\n" +
			indent(n.code) +
			spaces() + "ftq";
	}

	@Override
	protected String visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		return visit(n.variable) + " ← " + visit(n.value);
	}

	@Override
	protected String visit(AST.Return n) throws AlgoError.LocationError {
		String text = "retourne";
		if (show_bindings && n.function != null) {
			text += "@" + n.function.hashCode();
		}

		return text + " " + visit(n.value);
	}

	@Override
	protected String visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		return "+(" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		return "-(" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.Addition n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " + " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Subtraction n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " - " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Multiplication n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " * " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.IntegerDivision n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " ÷ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Modulo n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " mod " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.FloatDivision n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " / " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Equal n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " = " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.NotEqual n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " ≠ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.LessThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " < " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " ≤ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.GreaterThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " > " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " ≥ " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.And n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " et " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Or n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " ou " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Not n) throws AlgoError.LocationError {
		return "non (" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.IntegerCast n) throws AlgoError.LocationError {
		return "(entier) (" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.FloatCast n) throws AlgoError.LocationError {
		return "(réel) (" + visit(n.opd) + ")";
	}

	@Override
	protected String visit(AST.Variable n) throws AlgoError.LocationError {
		String text = n.id;
		if (show_bindings && n.declaration != null) {
			text += "@" + n.declaration.hashCode();
		}

		return text;
	}

	@Override
	protected String visit(AST.FunctionCall n) throws AlgoError.LocationError {
		String text = n.id + "(";

		boolean first = true;
		for (AST.ExpressionNode arg : n.arguments) {
			if (!first) {
				text += ", ";
			}
			text += visit(arg);

			first = false;
		}
		
		return text + ")";
	}

	@Override
	protected String visit(AST.BooleanLiteral n) throws AlgoError.LocationError {
		if (n.value) {
			return "vrai";
		} else {
			return "faux";
		}
	}

	@Override
	protected String visit(AST.IntegerLiteral n) throws AlgoError.LocationError {
		return String.valueOf(n.value);
	}

	@Override
	protected String visit(AST.FloatLiteral n) throws AlgoError.LocationError {
		return String.valueOf(n.value);
	}
}
