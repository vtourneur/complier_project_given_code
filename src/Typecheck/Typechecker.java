package Typecheck;

import java.util.ArrayList;
import java.util.List;

import AST.*;
import Print.Printer;

public class Typechecker extends Visitor<AST.TypeNode> {

	public static void typecheck(AST.Node n) throws Exception {
		Typechecker typechecker = new Typechecker();
		typechecker.visit(n);
	}

	private Typechecker() { }

	@Override
	protected AST.TypeNode visit(AST.Variable n) throws Exception {
		n.type = visit(n.declaration.type);

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.BooleanType n) throws Exception {
		return n;
	}

	@Override
	protected AST.TypeNode visit(AST.IntegerType n) throws Exception {
		return n;
	}

	@Override
	protected AST.TypeNode visit(AST.StringType n) throws Exception {
		return n;
	}

	@Override
	protected AST.TypeNode visit(AST.FunctionCall n) throws Exception {
		AST.VariableDeclarationList declarations = n.declaration.declarations;

		List<AST.TypeNode> expected_types = new ArrayList<AST.TypeNode>();
		for (AST.VariableDeclaration declaration : declarations.declarations) {
			expected_types.add(visit(declaration.type));
		}
		List<AST.TypeNode> types = new ArrayList<AST.TypeNode>();
		for (AST.Node arg : n.args) {
			types.add(visit(arg));
		}

		if (expected_types.size() < types.size()) {
			throw new Exception("Too many arguments for function " + n.id);
		} else if (expected_types.size() > types.size()) {
			throw new Exception("Missing arguments for function " + n.id);
		}

		for (int i = 0 ; i < expected_types.size() ; i++) {
			if (types.get(i) != expected_types.get(i)) {
				throw new Exception("Invalid type for argument " + (i + 1) + " of function \"" + n.id + "\": " + Printer.print(types.get(i)) + " (expecting " + Printer.print(expected_types.get(i)) + ")");
			}
		}

		n.type = visit(n.declaration.return_type);

		return n.type;
	}

	private static AST.TypeNode visitArithUOp(AST.TypeNode opd, String op) throws Exception {
		AST.TypeNode type;

		if (AST.IntegerType.get() == opd) {
			type = opd;
		} else {
			throw new Exception("Incompatible type for operator '" + op + "': " + Printer.print(opd));
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.UPlus n) throws Exception {
		n.type = visitArithUOp(visit(n.opd), "+");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.UMinus n) throws Exception {
		n.type = visitArithUOp(visit(n.opd), "-");

		return n.type;
	}

	private static AST.TypeNode visitArithOp(AST.TypeNode left, AST.TypeNode right, String op) throws Exception {
		AST.TypeNode type;

		if (AST.IntegerType.get() == left && AST.IntegerType.get() == right) {
			type = left;
		} else {
			throw new Exception("Incompatibles types for operator '" + op + "': " + Printer.print(left) + " and " + Printer.print(right));
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.Add n) throws Exception {
		AST.TypeNode left = visit(n.left);
		AST.TypeNode right = visit(n.right);

		if (AST.IntegerType.get() == left && AST.IntegerType.get() == right) {
			n.type = left;
		} else if (AST.StringType.get() == left && AST.StringType.get() == right) {
			n.type = left;
		} else {
			throw new Exception("Incompatibles types for operator '+': " + Printer.print(left) + " and " + Printer.print(right));
		}

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Sub n) throws Exception {
		n.type = visitArithOp(visit(n.left), visit(n.right), "-");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Mult n) throws Exception {
		n.type = visitArithOp(visit(n.left), visit(n.right), "*");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Div n) throws Exception {
		n.type = visitArithOp(visit(n.left), visit(n.right), "/");

		return n.type;
	}

	private static AST.TypeNode visitCompOp(AST.TypeNode left, AST.TypeNode right, String op) throws Exception {
		AST.TypeNode type;

		if (right == left) {
			type = AST.BooleanType.get();
		} else {
			throw new Exception("Incompatibles types for operator '" + op + "': " + Printer.print(left) + " and " + Printer.print(right));
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.Equal n) throws Exception {
		n.type = visitCompOp(visit(n.left), visit(n.right), "=");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.NotEqual n) throws Exception {
		n.type = visitCompOp(visit(n.left), visit(n.right), "≠");

		return n.type;
	}

	private static AST.TypeNode visitArithCompOp(AST.TypeNode left, AST.TypeNode right, String op) throws Exception {
		AST.TypeNode type;

		if (AST.IntegerType.get() == left && AST.IntegerType.get() == right) {
			type = AST.BooleanType.get();
		} else {
			throw new Exception("Incompatibles types for operator '" + op + "': " + Printer.print(left) + " and " + Printer.print(right));
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.Inf n) throws Exception {
		n.type = visitArithCompOp(visit(n.left), visit(n.right), "<");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.InfEq n) throws Exception {
		n.type = visitArithCompOp(visit(n.left), visit(n.right), "≤");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Sup n) throws Exception {
		n.type = visitArithCompOp(visit(n.left), visit(n.right), ">");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.SupEq n) throws Exception {
		n.type = visitArithCompOp(visit(n.left), visit(n.right), "≥");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Not n) throws Exception {
		AST.TypeNode opd = visit(n.opd);

		if (AST.BooleanType.get() == opd) {
			n.type = opd;
		} else {
			throw new Exception("Incompatible type for operator 'non' : " + Printer.print(opd));
		}

		return n.type;
	}

	private static AST.TypeNode visitLogicOp(AST.TypeNode left, AST.TypeNode right, String op) throws Exception {
		AST.TypeNode type;

		if (AST.BooleanType.get() == left && AST.BooleanType.get() == right) {
			type = left;
		} else {
			throw new Exception("Incompatibles types for operator '" + op + "': " + Printer.print(left) + " and " + Printer.print(right));
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.And n) throws Exception {
		n.type = visitLogicOp(visit(n.left), visit(n.right), "et");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Or n) throws Exception {
		n.type = visitLogicOp(visit(n.left), visit(n.right), "ou");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.BooleanLiteral n) throws Exception {
		n.type = AST.BooleanType.get();

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.IntegerLiteral n) throws Exception {
		n.type = AST.IntegerType.get();

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.StringLiteral n) throws Exception {
		n.type = AST.StringType.get();

		return n.type;
	}
}
