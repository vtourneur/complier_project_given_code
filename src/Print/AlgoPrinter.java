package Print;

import AST.AST;

public class AlgoPrinter extends Printer {

	protected String indent(AST.Node node) throws AlgoError.LocationError {
		AlgoPrinter printer = new AlgoPrinter(indent + 1);
		return printer.visit(node);
	}

	public AlgoPrinter() {
		super(0);
	}

	private AlgoPrinter(int indent) {
		super(indent);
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
		return n.id + " : " + visit(n.type);
	}

	@Override
	protected String visit(AST.FunctionDeclaration n) throws AlgoError.LocationError {
		String s1 = "";
		if (n.lexicon.declarations.size() != 0) {
			s1 = spaces() + "lexique\n" + spaces() + step() + indent(n.lexicon) + "\n";
		}

		String s2 = spaces() + "fonction " + n.id + "(" + visit(n.arguments) + ")";

		String s3 = "";
		if (n.return_type != AST.VoidType.get()) {
			s3 = " : " + visit(n.return_type);
		}

		return s1 + s2 + s3 + "\n" + spaces() + "début\n" + indent(n.code) + spaces() + "fin\n";
	}

	@Override
	protected String visit(AST.VoidType n) {
		return "vide";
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
	protected String visit(AST.StringType n) {
		return "chaîne";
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
		return visit(n.expr);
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
	protected String visit(AST.For n) throws AlgoError.LocationError {
		return "pour " + n.declaration.id + " de " + visit(n.first) + " à " + visit(n.last) + " faire\n" +
			indent(n.code) +
			spaces() + "fpour";
	}

	@Override
	protected String visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		return visit(n.variable) + " ← " + visit(n.value);
	}

	@Override
	protected String visit(AST.Return n) throws AlgoError.LocationError {
		return "retourne " + visit(n.value);
	}

	@Override
	protected String visit(AST.JavaCode n) throws AlgoError.LocationError {
		return "// Java code @" + n.hashCode();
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

	@Override
	protected String visit(AST.StringLiteral n) throws AlgoError.LocationError {
		return "\"" + n.value + "\"";
	}
}
