package Algo;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) {
		return n.accept(this);
	}

	protected T visit(AST.Program n) {
		for (AST.FunctionDefinition function : n.functions) {
			visit(function);
		}

		return null;
	}

	protected T visit(AST.FunctionDefinition n) {
		for (AST.Node argument : n.arguments) {
			visit(argument);
		}
		visit(n.return_type);
		visit(n.code);

		return null;
	}

	protected T visit(AST.BooleanType n) {
		return null;
	}

	protected T visit(AST.IntegerType n) {
		return null;
	}

	protected T visit(AST.FloatType n) {
		return null;
	}

	protected T visit(AST.StatementList n) {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	protected T visit(AST.ExpressionStatement n) {
		visit(n.expression);

		return null;
	}


	protected T visit(AST.VariableDeclaration n) {
		visit(n.type);

		return null;
	}

	protected T visit(AST.IfThenElse n) {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	protected T visit(AST.While n) {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	protected T visit(AST.VariableAssignation n) {
		visit(n.variable);
		visit(n.value);

		return null;
	}

	protected T visit(AST.Return n) {
		visit(n.value);

		return null;
	}

	protected T visit(AST.UnaryPlus n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.UnaryMinus n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Addition n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Subtraction n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Multiplication n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.IntegerDivision n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Modulo n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.FloatDivision n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GreaterThan n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GreaterOrEqualThan n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LessThan n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LessOrEqualThan n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Equal n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NotEqual n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.And n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Or n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Not n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.IntegerCast n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.FloatCast n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Variable n) {
		return null;
	}

	protected T visit(AST.FunctionCall n) {
		for (AST.Node expr : n.arguments) {
			visit(expr);
		}

		return null;
	}

	protected T visit(AST.BooleanLiteral n) {
		return null;
	}

	protected T visit(AST.IntegerLiteral n) {
		return null;
	}

	protected T visit(AST.FloatLiteral n) {
		return null;
	}
}
