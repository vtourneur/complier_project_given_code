package Print;

import Algo.AST;
import Algo.Visitor;

public class AlgoPrinter extends Visitor<String> {

	private int indent;
	private boolean show_bindings;
	private boolean show_types;

	private static final int step = 2;

	public AlgoPrinter() {
		this.indent = 0;
		this.show_bindings = false;
		this.show_types = false;
	}

	private AlgoPrinter(boolean show_bindings, boolean show_types) {
		this.indent = 0;
		this.show_bindings = show_bindings;
		this.show_types = show_types;
	}

	private AlgoPrinter(int indent, boolean show_bindings, boolean show_types) {
		this.indent = indent;
		this.show_bindings = show_bindings;
		this.show_types = show_types;
	}

	public static AlgoPrinter withOptions(boolean show_bindings, boolean show_types) {
		return new AlgoPrinter(show_bindings, show_types);
	}

	protected String indent(AST.Node node) throws AlgoError.LocationError {
		AlgoPrinter printer = new AlgoPrinter(indent + step, show_bindings, show_types);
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
			text += "\033[48;5;26m@" + n.hashCode() + "\033[0m";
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
			text += "\033[48;5;26m@" + n.hashCode() + "\033[0m";
		}
		text += "(" + visit(n.arguments) + ")" + " : " + visit(n.return_type)
			+ "\n" + spaces() + "début\n" + indent(n.code) + spaces() + "fin\n";

		return text;
	}

	private String color_type(AST.ExpressionNode n) {
		if (show_types) {
			if (n.type != null) {
				if (n.type == AST.BooleanType.get()) {
					return "\033[48;5;18m"; 
				} else if (n.type == AST.IntegerType.get()) {
					return "\033[48;5;52m"; 
				} else if (n.type == AST.FloatType.get()) {
					return "\033[48;5;22m"; 
				}
			} else {
				return "\033[0m";
			}
		}
		return "";
	}

	private String stop_color() {
		if (show_types) {
			return "\033[0m";
		} else {
			return "";
		}
	}

	@Override
	protected String visit(AST.BooleanType n) {
		if (show_types) {
			return "\033[48;5;18mbooléen\033[0m";
		} else {
			return "booléen";
		}
	}

	@Override
	protected String visit(AST.IntegerType n) {
		if (show_types) {
			return "\033[48;5;52mentier\033[0m";
		} else {
			return "entier";
		}
	}

	@Override
	protected String visit(AST.FloatType n) {
		if (show_types) {
			return "\033[48;5;22mréel\033[0m";
		} else {
			return "réel";
		}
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
			text += "\033[48;5;26m@" + n.function.hashCode() + "\033[0m";
		}

		return text + " " + visit(n.value);
	}

	@Override
	protected String visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		return color_type(n) + "+(" + visit(n.opd) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		return color_type(n) + "-(" + visit(n.opd) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Addition n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " + " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Subtraction n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " - " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Multiplication n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " * " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.IntegerDivision n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " ÷ " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Modulo n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " mod " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.FloatDivision n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " / " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Equal n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " = " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.NotEqual n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " ≠ " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.LessThan n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " < " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " ≤ " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.GreaterThan n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " > " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " ≥ " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.And n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " et " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Or n) throws AlgoError.LocationError {
		return color_type(n) + "(" + visit(n.left) + color_type(n) + " ou " + visit(n.right) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Not n) throws AlgoError.LocationError {
		return color_type(n) + "non (" + visit(n.opd) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.IntegerCast n) throws AlgoError.LocationError {
		return color_type(n) + "(entier) (" + visit(n.opd) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.FloatCast n) throws AlgoError.LocationError {
		return color_type(n) + "(réel) (" + visit(n.opd) + color_type(n) + ")" + stop_color();
	}

	@Override
	protected String visit(AST.Variable n) throws AlgoError.LocationError {
		String text = color_type(n) + n.id;
		if (show_bindings && n.declaration != null) {
			text += "\033[48;5;26m@" + n.declaration.hashCode() + "\033[0m";
		}

		return text + stop_color();
	}

	@Override
	protected String visit(AST.FunctionCall n) throws AlgoError.LocationError {
		String text = color_type(n) + n.id;

		if (show_bindings && n.declaration != null) {
			text += "\033[48;5;26m@" + n.declaration.hashCode() + "\033[0m";
		}

		text += "(";
		boolean first = true;
		for (AST.ExpressionNode arg : n.arguments) {
			if (!first) {
				text += ", ";
			}
			text += visit(arg) + color_type(n);

			first = false;
		}
		
		return text + ")" + stop_color();
	}

	@Override
	protected String visit(AST.BooleanLiteral n) throws AlgoError.LocationError {
		if (n.value) {
			return color_type(n) + "vrai" + stop_color();
		} else {
			return color_type(n) + "faux" + stop_color();
		}
	}

	@Override
	protected String visit(AST.IntegerLiteral n) throws AlgoError.LocationError {
		return color_type(n) + String.valueOf(n.value) + stop_color();
	}

	@Override
	protected String visit(AST.FloatLiteral n) throws AlgoError.LocationError {
		return color_type(n) + String.valueOf(n.value) + stop_color();
	}
}
