package AST;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) throws AlgoError.LocationError {
		return n.accept(this);
	}

	protected T visit(AST.Algo n) throws AlgoError.LocationError {
		for (AST.FunctionDeclaration function : n.functions) {
			visit(function);
		}

		return null;
	}

	protected T visit(AST.VariableDeclarationList n) throws AlgoError.LocationError {
		for (AST.Node declaration : n.declarations) {
			visit(declaration);
		}

		return null;
	}

	protected T visit(AST.FunctionDeclaration n) throws AlgoError.LocationError {
		visit(n.arguments);
		if (n.return_type != null) {
			visit(n.return_type);
		}
		visit(n.code);

		return null;
	}

	protected T visit(AST.VoidType n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.BooleanType n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.IntegerType n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.FloatType n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.StringType n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.Code n) throws AlgoError.LocationError {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	protected T visit(AST.ExpressionStatement n) throws AlgoError.LocationError {
		visit(n.expr);

		return null;
	}


	protected T visit(AST.VariableDeclaration n) throws AlgoError.LocationError {
		visit(n.type);

		return null;
	}

	protected T visit(AST.IfThenElse n) throws AlgoError.LocationError {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	protected T visit(AST.While n) throws AlgoError.LocationError {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	protected T visit(AST.For n) throws AlgoError.LocationError {
		visit(n.first);
		visit(n.last);
		visit(n.code);

		return null;
	}

	protected T visit(AST.VariableAssignation n) throws AlgoError.LocationError {
		visit(n.variable);
		visit(n.value);

		return null;
	}

	protected T visit(AST.Return n) throws AlgoError.LocationError {
		visit(n.value);

		return null;
	}

	protected T visit(AST.JavaCode n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.UnaryPlus n) throws AlgoError.LocationError {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.UnaryMinus n) throws AlgoError.LocationError {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Addition n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Subtraction n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Multiplication n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.IntegerDivision n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Modulo n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.FloatDivision n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GreaterThan n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LessThan n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LessOrEqualThan n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Equal n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NotEqual n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.And n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Or n) throws AlgoError.LocationError {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Not n) throws AlgoError.LocationError {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Variable n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.FunctionCall n) throws AlgoError.LocationError {
		for (AST.Node expr : n.args) {
			visit(expr);
		}

		return null;
	}

	protected T visit(AST.BooleanLiteral n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.IntegerLiteral n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.FloatLiteral n) throws AlgoError.LocationError {
		return null;
	}

	protected T visit(AST.StringLiteral n) throws AlgoError.LocationError {
		return null;
	}
}
