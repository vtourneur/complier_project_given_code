package AST;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) throws AlgoError.Error {
		return n.accept(this);
	}

	protected T visit(AST.Algo n) throws AlgoError.Error {
		for (AST.FunctionDeclaration function : n.functions) {
			visit(function);
		}

		return null;
	}

	protected T visit(AST.VariableDeclarationList n) throws AlgoError.Error {
		for (AST.Node declaration : n.declarations) {
			visit(declaration);
		}

		return null;
	}

	protected T visit(AST.FunctionDeclaration n) throws AlgoError.Error {
		visit(n.arguments);
		if (n.return_type != null) {
			visit(n.return_type);
		}
		visit(n.code);

		return null;
	}

	protected T visit(AST.VoidType n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.IntegerType n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.BooleanType n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.StringType n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.Code n) throws AlgoError.Error {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	protected T visit(AST.ExpressionStatement n) throws AlgoError.Error {
		visit(n.expr);

		return null;
	}


	protected T visit(AST.VariableDeclaration n) throws AlgoError.Error {
		visit(n.type);

		return null;
	}

	protected T visit(AST.IfThenElse n) throws AlgoError.Error {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	protected T visit(AST.While n) throws AlgoError.Error {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	protected T visit(AST.For n) throws AlgoError.Error {
		visit(n.first);
		visit(n.last);
		visit(n.code);

		return null;
	}

	protected T visit(AST.VariableAssignation n) throws AlgoError.Error {
		visit(n.variable);
		visit(n.value);

		return null;
	}

	protected T visit(AST.Return n) throws AlgoError.Error {
		visit(n.value);

		return null;
	}

	protected T visit(AST.UPlus n) throws AlgoError.Error {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.UMinus n) throws AlgoError.Error {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Add n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Sub n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Mult n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Div n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Sup n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.SupEq n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Inf n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.InfEq n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Equal n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NotEqual n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.And n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Or n) throws AlgoError.Error {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Not n) throws AlgoError.Error {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Variable n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.FunctionCall n) throws AlgoError.Error {
		for (AST.Node expr : n.args) {
			visit(expr);
		}

		return null;
	}

	protected T visit(AST.BooleanLiteral n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.IntegerLiteral n) throws AlgoError.Error {
		return null;
	}

	protected T visit(AST.StringLiteral n) throws AlgoError.Error {
		return null;
	}
}
