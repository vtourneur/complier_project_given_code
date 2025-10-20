package Typecheck;

import java.util.ArrayList;
import java.util.List;

import Algo.AST;
import Algo.Visitor;

public class Typechecker extends Visitor<AST.Type> {

	public static void typecheck(AST.Node n) throws AlgoError.LocationError {
		Typechecker typechecker = new Typechecker();
		typechecker.visit(n);
	}

	private Typechecker() { }

	@Override
	protected AST.Type visit(AST.Variable n) throws AlgoError.LocationError {
		n.type = n.declaration.type;

		return n.type;
	}

	private AST.Expression checkFloat(AST.Expression n) throws AlgoError.LocationError {
		AST.Type type = n.type;

		if (type == AST.FloatType.get()) {
			return n;
		} else if (type == AST.IntegerType.get()) {
			AST.FloatCast res = new AST.FloatCast(n.location, n);
			return res;
		} else {
			return null;
		}
	}

	private AST.Expression checkInteger(AST.Expression n) throws AlgoError.LocationError {
		AST.Type type = n.type;

		if (type == AST.IntegerType.get()) {
			return n;
		} else if (type == AST.FloatType.get()) {
			AST.IntegerCast res = new AST.IntegerCast(n.location, n);
			return res;
		} else {
			return null;
		}
	}

	private AST.Expression checkBoolean(AST.Expression n) throws AlgoError.LocationError {
		AST.Type type = n.type;

		if (type == AST.BooleanType.get()) {
			return n;
		} else {
			return null;
		}
	}

	private AST.Expression checkType(AST.Expression n, AST.Type expected_type) throws AlgoError.LocationError {
		if (n.type == null) {
			visit(n);
		}
		if (expected_type == AST.BooleanType.get()) {
			return checkBoolean(n);
		} else if (expected_type == AST.IntegerType.get()) {
			return checkInteger(n);
		} else if (expected_type == AST.FloatType.get()) {
			return checkFloat(n);
		}
		return null;
	}

	@Override
	protected AST.Type visit(AST.FunctionCall n) throws AlgoError.LocationError {
		List<AST.Type> expected_types = new ArrayList<AST.Type>();
		for (AST.VariableDeclaration declaration : n.declaration.arguments) {
			expected_types.add(declaration.type);
		}

		if (expected_types.size() < n.arguments.size()) {
			throw new Errors.TooManyArgumentsFunction(n);
		} else if (expected_types.size() > n.arguments.size()) {
			throw new Errors.NotEnoughArgumentsFunction(n);
		}

		for (int i = 0 ; i < expected_types.size() ; i++) {
			AST.Expression argument = checkType(n.arguments.get(i), expected_types.get(i));
			if (argument == null) {
				throw new Errors.InvalidTypeFunctionArgument(n, n.arguments.get(i), i);
			} else {
				n.arguments.set(i, argument);
			}
		}

		n.type = n.declaration.return_type;

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		AST.Type expected_type = visit(n.variable);

		AST.Expression expression = checkType(n.value, expected_type);
		if (expression == null) {
			throw new Errors.InvalidTypeVariableAssignation(n);
		} else {
			n.value = expression;
		}

		return null;
	}

	@Override
	protected AST.Type visit(AST.Return n) throws AlgoError.LocationError {
		AST.Type expected_type = n.function.return_type;

		AST.Expression expression = checkType(n.value, expected_type);
		if (expression == null) {
			throw new Errors.InvalidTypeReturn(n);
		} else {
			n.value = expression;
		}

		return null;
	}

	@Override
	protected AST.Type visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		AST.Type type = visit(n.opd);

		if (AST.IntegerType.get() != type && AST.FloatType.get () != type) {
			throw new Errors.InvalidTypeUnaryOp(n, type, "-");
		} else {
			n.type = type;
		}
		return n.type;
	}

	@Override
	protected AST.Type visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		AST.Type type = visit(n.opd);

		if (AST.IntegerType.get() != type && AST.FloatType.get () != type) {
			throw new Errors.InvalidTypeUnaryOp(n, type, "-");
		} else {
			n.type = type;
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Addition n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "+");
			} else {
				n.left = left_expression;
				n.right = right_expression;
				n.type = AST.FloatType.get();
			}
		} else if (AST.IntegerType.get() == left_type && AST.IntegerType.get() == right_type) {
			n.type = AST.IntegerType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "+");
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Subtraction n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "-");
			} else {
				n.left = left_expression;
				n.right = right_expression;
				n.type = AST.FloatType.get();
			}
		} else if (AST.IntegerType.get() == left_type && AST.IntegerType.get() == right_type) {
			n.type = AST.IntegerType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "-");
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Multiplication n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "*");
			} else {
				n.left = left_expression;
				n.right = right_expression;
				n.type = AST.FloatType.get();
			}
		} else if (AST.IntegerType.get() == left_type && AST.IntegerType.get() == right_type) {
			n.type = AST.IntegerType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "*");
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.IntegerDivision n) throws AlgoError.LocationError {
		AST.Expression left_expression = checkType(n.left, AST.IntegerType.get());
		AST.Expression right_expression = checkType(n.right, AST.IntegerType.get());

		if (left_expression == null || right_expression == null) {
			throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "÷");
		} else {
			n.left = left_expression;
			n.right = right_expression;
			n.type = AST.IntegerType.get();
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Modulo n) throws AlgoError.LocationError {
		AST.Expression left_expression = checkType(n.left, AST.IntegerType.get());
		AST.Expression right_expression = checkType(n.right, AST.IntegerType.get());

		if (left_expression == null || right_expression == null) {
			throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "mod");
		} else {
			n.left = left_expression;
			n.right = right_expression;
			n.type = AST.IntegerType.get();
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.FloatDivision n) throws AlgoError.LocationError {
		AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
		AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

		if (left_expression == null || right_expression == null) {
			throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "mod");
		} else {
			n.left = left_expression;
			n.right = right_expression;
			n.type = AST.FloatType.get();
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Equal n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (right_type == left_type) {
			n.type = AST.BooleanType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "=");
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.NotEqual n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (right_type == left_type) {
			n.type = AST.BooleanType.get();
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "!=");
		}

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.LessThan n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "<");
			} else {
				n.left = left_expression;
				n.right = right_expression;
			}
		} else if (AST.IntegerType.get() != left_type || AST.IntegerType.get() != right_type) {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "<");
		}

		n.type = AST.BooleanType.get();
		return n.type;
	}

	@Override
	protected AST.Type visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, "<=");
			} else {
				n.left = left_expression;
				n.right = right_expression;
			}
		} else if (AST.IntegerType.get() != left_type || AST.IntegerType.get() != right_type) {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, "<=");
		}

		n.type = AST.BooleanType.get();
		return n.type;
	}

	@Override
	protected AST.Type visit(AST.GreaterThan n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, ">");
			} else {
				n.left = left_expression;
				n.right = right_expression;
			}
		} else if (AST.IntegerType.get() != left_type || AST.IntegerType.get() != right_type) {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, ">");
		}

		n.type = AST.BooleanType.get();
		return n.type;
	}

	@Override
	protected AST.Type visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		AST.Type left_type = visit(n.left);
		AST.Type right_type = visit(n.right);

		if (AST.FloatType.get() == left_type || AST.FloatType.get() == right_type) {
			AST.Expression left_expression = checkType(n.left, AST.FloatType.get());
			AST.Expression right_expression = checkType(n.right, AST.FloatType.get());

			if (left_expression == null || right_expression == null) {
				throw new Errors.InvalidTypeOp(n, n.left.type, n.right.type, ">=");
			} else {
				n.left = left_expression;
				n.right = right_expression;
			}
		} else if (AST.IntegerType.get() != left_type || AST.IntegerType.get() != right_type) {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, ">=");
		}

		n.type = AST.BooleanType.get();
		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Not n) throws AlgoError.LocationError {
		AST.Type opd_type = visit(n.opd);

		if (AST.BooleanType.get() == opd_type) {
			n.type = opd_type;
		} else {
			throw new Errors.InvalidTypeUnaryOp(n, opd_type, "non");
		}

		return n.type;
	}

	private static AST.Type visitLogicOp(AST.Expression n, AST.Type left_type, AST.Type right_type, String op) throws AlgoError.LocationError {
		AST.Type type;

		if (AST.BooleanType.get() == left_type && AST.BooleanType.get() == right_type) {
			type = left_type;
		} else {
			throw new Errors.InvalidTypeOp(n, left_type, right_type, op);
		}

		return type;
	}

	@Override
	protected AST.Type visit(AST.And n) throws AlgoError.LocationError {
		n.type = visitLogicOp(n, visit(n.left), visit(n.right), "et");

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.Or n) throws AlgoError.LocationError {
		n.type = visitLogicOp(n, visit(n.left), visit(n.right), "ou");

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.BooleanLiteral n) throws AlgoError.LocationError {
		n.type = AST.BooleanType.get();

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.IntegerLiteral n) throws AlgoError.LocationError {
		n.type = AST.IntegerType.get();

		return n.type;
	}

	@Override
	protected AST.Type visit(AST.FloatLiteral n) throws AlgoError.LocationError {
		n.type = AST.FloatType.get();

		return n.type;
	}
}
