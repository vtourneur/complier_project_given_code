package Typecheck;

import java.util.ArrayList;
import java.util.List;

import Algo.AST;
import Algo.Visitor;

public class Typechecker extends Visitor<AST.TypeNode> {

	public static void typecheck(AST.Node n) throws AlgoError.LocationError {
		Typechecker typechecker = new Typechecker();
		typechecker.visit(n);
	}

	private Typechecker() { }

	@Override
	protected AST.TypeNode visit(AST.Variable n) throws AlgoError.LocationError {
		n.type = n.declaration.type;

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.FunctionCall n) throws AlgoError.LocationError {
		AST.VariableDeclarationList arguments = n.declaration.arguments;

		List<AST.TypeNode> expected_types = new ArrayList<AST.TypeNode>();
		for (AST.VariableDeclaration declaration : arguments.declarations) {
			expected_types.add(declaration.type);
		}
		List<AST.TypeNode> types = new ArrayList<AST.TypeNode>();
		for (AST.ExpressionNode arg : n.args) {
			types.add(visit(arg));
		}

		if (expected_types.size() < types.size()) {
			throw new Errors.TooManyArgumentsFunction(n);
		} else if (expected_types.size() > types.size()) {
			throw new Errors.NotEnoughArgumentsFunction(n);
		}

		for (int i = 0 ; i < expected_types.size() ; i++) {
			if (types.get(i) != expected_types.get(i)) {
				throw new Errors.InvalidTypeFunctionArgument(n, n.args.get(i), i);
			}
		}

		n.type = n.declaration.return_type;

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		AST.TypeNode expected_type = visit(n.variable);
		AST.TypeNode type = visit(n.value);

		if (expected_type != type) {
			throw new Errors.InvalidTypeVariableAssignation(n);
		}

		return null;
	}

	@Override
	protected AST.TypeNode visit(AST.Return n) throws AlgoError.LocationError {
		AST.TypeNode type = visit(n.value);

		if (type != n.function.return_type) {
			throw new Errors.InvalidTypeReturn(n);
		}

		return null;
	}

	private static AST.TypeNode visitArithUnaryOp(AST.ExpressionNode n, AST.TypeNode opd_type, String op) throws AlgoError.LocationError {
		AST.TypeNode type;

		if (AST.IntegerType.get() == opd_type) {
			type = opd_type;
		} else {
			throw new Errors.InvalidTypeUnaryOp(n, opd_type, op);
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		n.type = visitArithUnaryOp(n, visit(n.opd), "+");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		n.type = visitArithUnaryOp(n, visit(n.opd), "-");

		return n.type;
	}

	private static AST.TypeNode visitArithOp(AST.ExpressionNode n, boolean integerOp, boolean floatOp, AST.TypeNode left_type, AST.TypeNode right_type, String op) throws AlgoError.LocationError {
		AST.TypeNode type;

		if (integerOp && AST.IntegerType.get() == left_type && AST.IntegerType.get() == right_type) {
			type = left_type;
		} else if (floatOp && AST.FloatType.get() == left_type && AST.FloatType.get() == right_type) {
			type = left_type;
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, op);
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.Addition n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, true, true, visit(n.left), visit(n.right), "+");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Subtraction n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, true, true, visit(n.left), visit(n.right), "-");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Multiplication n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, true, true, visit(n.left), visit(n.right), "*");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.IntegerDivision n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, true, false, visit(n.left), visit(n.right), "÷");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Modulo n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, true, false, visit(n.left), visit(n.right), "mod");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.FloatDivision n) throws AlgoError.LocationError {
		n.type = visitArithOp(n, false, true, visit(n.left), visit(n.right), "/");

		return n.type;
	}


	private static AST.TypeNode visitCompOp(AST.ExpressionNode n, AST.TypeNode left_type, AST.TypeNode right_type, String op) throws AlgoError.LocationError {
		AST.TypeNode type;

		if (right_type == left_type) {
			type = AST.BooleanType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, op);
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.Equal n) throws AlgoError.LocationError {
		n.type = visitCompOp(n, visit(n.left), visit(n.right), "=");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.NotEqual n) throws AlgoError.LocationError {
		n.type = visitCompOp(n, visit(n.left), visit(n.right), "≠");

		return n.type;
	}

	private static AST.TypeNode visitArithCompOp(AST.ExpressionNode n, AST.TypeNode left_type, AST.TypeNode right_type, String op) throws AlgoError.LocationError {
		AST.TypeNode type;

		if (AST.IntegerType.get() == left_type && AST.IntegerType.get() == right_type) {
			type = AST.BooleanType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, op);
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.LessThan n) throws AlgoError.LocationError {
		n.type = visitArithCompOp(n, visit(n.left), visit(n.right), "<");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		n.type = visitArithCompOp(n, visit(n.left), visit(n.right), "≤");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.GreaterThan n) throws AlgoError.LocationError {
		n.type = visitArithCompOp(n, visit(n.left), visit(n.right), ">");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		n.type = visitArithCompOp(n, visit(n.left), visit(n.right), "≥");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Not n) throws AlgoError.LocationError {
		AST.TypeNode opd_type = visit(n.opd);

		if (AST.BooleanType.get() == opd_type) {
			n.type = opd_type;
		} else {
			throw new Errors.InvalidTypeUnaryOp(n, opd_type, "non");
		}

		return n.type;
	}

	private static AST.TypeNode visitLogicOp(AST.ExpressionNode n, AST.TypeNode left_type, AST.TypeNode right_type, String op) throws AlgoError.LocationError {
		AST.TypeNode type;

		if (AST.BooleanType.get() == left_type && AST.BooleanType.get() == right_type) {
			type = left_type;
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, op);
		}

		return type;
	}

	@Override
	protected AST.TypeNode visit(AST.And n) throws AlgoError.LocationError {
		n.type = visitLogicOp(n, visit(n.left), visit(n.right), "et");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.Or n) throws AlgoError.LocationError {
		n.type = visitLogicOp(n, visit(n.left), visit(n.right), "ou");

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.BooleanLiteral n) throws AlgoError.LocationError {
		n.type = AST.BooleanType.get();

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.IntegerLiteral n) throws AlgoError.LocationError {
		n.type = AST.IntegerType.get();

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.FloatLiteral n) throws AlgoError.LocationError {
		n.type = AST.FloatType.get();

		return n.type;
	}

	@Override
	protected AST.TypeNode visit(AST.StringLiteral n) throws AlgoError.LocationError {
		n.type = AST.StringType.get();

		return n.type;
	}
}
