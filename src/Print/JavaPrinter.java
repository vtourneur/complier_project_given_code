package Print;

import Algo.AST;

public class JavaPrinter extends Printer {

	private String class_name;

	@Override
	protected Printer create(int indent) {
		return new JavaPrinter(indent);
	}

	public JavaPrinter(String class_name) {
		super(0);

		this.class_name = class_name;
	}

	private JavaPrinter(int indent) {
		super(indent);
	}

	@Override
	protected String visit(AST.Algo n) throws AlgoError.LocationError {
		String text = spaces() + "public class " + class_name + " {\n";

		for (AST.FunctionDeclaration function : n.functions) {
			text += indent(function);
		}

		return text + spaces() + "}\n";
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
		return visit(n.type) + " " + n.id;
	}

	@Override
	protected String visit(AST.FunctionDeclaration n) throws AlgoError.LocationError {
		String s1 = "";
		// lexicon

		String s2 = spaces() + "public static " + visit(n.return_type) + " " + n.id + "(" + visit(n.arguments) + ")";

		return s1 + s2 + " {\n" + indent(n.code) + spaces() + "}\n";
	}

	@Override
	protected String visit(AST.VoidType n) {
		return "void";
	}

	@Override
	protected String visit(AST.BooleanType n) {
		return "boolean";
	}

	@Override
	protected String visit(AST.IntegerType n) {
		return "int";
	}

	@Override
	protected String visit(AST.FloatType n) {
		return "float";
	}

	@Override
	protected String visit(AST.StringType n) {
		return "String";
	}

	@Override
	protected String visit(AST.Code n) throws AlgoError.LocationError {
		String text = "";
		for (AST.StatementNode stat : n.statements) {
			text += spaces() + visit(stat) + ";\n";
		}
		return text;
	}

	@Override
	protected String visit(AST.ExpressionStatement n) throws AlgoError.LocationError {
		return visit(n.expression);
	}

	@Override
	protected String visit(AST.IfThenElse n) throws AlgoError.LocationError {
		return "if (" + visit(n.cond) + ") {\n" +
			indent(n.if_code) +
			spaces() + "} else {\n" +
			indent(n.else_code) +
			spaces() + "}";
	}

	@Override
	protected String visit(AST.While n) throws AlgoError.LocationError {
		return "while (" + visit(n.cond) + ") {\n" +
			indent(n.code) +
			spaces() + "}";
	}

	@Override
	protected String visit(AST.For n) throws AlgoError.LocationError {
		return "for (" + n.declaration.id + " = " + visit(n.first) + " ; " + n.declaration.id + " <= " + visit(n.last) + " ; " + n.declaration.id + "++) {\n" +
			indent(n.code) +
			spaces() + "}";
	}

	@Override
	protected String visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		return visit(n.variable) + " = " + visit(n.value);
	}

	@Override
	protected String visit(AST.Return n) throws AlgoError.LocationError {
		return "return " + visit(n.value);
	}

	@Override
	protected String visit(AST.JavaCode n) throws AlgoError.LocationError {
		return n.java_code;
	}


	@Override
	protected String visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		return "+" + visit(n.opd);
	}

	@Override
	protected String visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		return "-" + visit(n.opd);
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
		return "(" + visit(n.left) + " / " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Modulo n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " % " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.FloatDivision n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " / " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Equal n) throws AlgoError.LocationError {
		return visit(n.left) + ".equals(" + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.NotEqual n) throws AlgoError.LocationError {
		return "!" + visit(n.left) + ".equals(" + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.LessThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " < " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " <= " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.GreaterThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " > " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " >= " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.And n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " && " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Or n) throws AlgoError.LocationError {
		return "(" + visit(n.left) + " || " + visit(n.right) + ")";
	}

	@Override
	protected String visit(AST.Not n) throws AlgoError.LocationError {
		return "!" + visit(n.opd) + "";
	}

	@Override
	protected String visit(AST.Variable n) throws AlgoError.LocationError {
		return n.id;
	}

	@Override
	protected String visit(AST.FunctionCall n) throws AlgoError.LocationError {
		String text = n.id + "(";

		boolean first = true;
		for (AST.ExpressionNode arg : n.args) {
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
			return "true";
		} else {
			return "false";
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

	@Override
	protected String visit(AST.StringLiteral n) throws AlgoError.LocationError {
		return "\"" + n.value + "\"";
	}
}
