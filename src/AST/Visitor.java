package AST;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) throws Exception {
		return n.accept(this);
	}

	protected T visit(AST.Algo n) throws Exception {
		visit(n.declarations);
		visit(n.function);

		return null;
	}

	protected T visit(AST.VariableDeclarationList n) throws Exception {
		for (AST.Node declaration : n.declarations) {
			visit(declaration);
		}

		return null;
	}

	protected T visit(AST.VariableDeclaration n) throws Exception {
		visit(n.type);

		return null;
	}

	protected T visit(AST.FunctionDeclaration n) throws Exception {
		visit(n.declarations);
		if (n.return_type != null) {
			visit(n.return_type);
		}
		visit(n.code);

		return null;
	}

	protected T visit(AST.VoidType n) throws Exception {
		return null;
	}

	protected T visit(AST.IntegerType n) throws Exception {
		return null;
	}

	protected T visit(AST.BooleanType n) throws Exception {
		return null;
	}

	protected T visit(AST.StringType n) throws Exception {
		return null;
	}

	protected T visit(AST.Code n) throws Exception {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	protected T visit(AST.ExpressionStatement n) throws Exception {
		visit(n.expr);

		return null;
	}

	protected T visit(AST.IfThenElse n) throws Exception {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	protected T visit(AST.While n) throws Exception {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	protected T visit(AST.For n) throws Exception {
		visit(n.first);
		visit(n.last);
		visit(n.code);

		return null;
	}

	protected T visit(AST.Assign n) throws Exception {
		visit(n.lvalue);
		visit(n.value);

		return null;
	}

	protected T visit(AST.Return n) throws Exception {
		visit(n.value);

		return null;
	}

	protected T visit(AST.UPlus n) throws Exception {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.UMinus n) throws Exception {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Add n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Sub n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Mult n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Div n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Sup n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.SupEq n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Inf n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.InfEq n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Equal n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NotEqual n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.And n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Or n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Not n) throws Exception {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Variable n) throws Exception {
		return null;
	}

	protected T visit(AST.FunctionCall n) throws Exception {
		for (AST.Node expr : n.args) {
			visit(expr);
		}

		return null;
	}

	protected T visit(AST.BooleanLiteral n) throws Exception {
		return null;
	}

	protected T visit(AST.IntegerLiteral n) throws Exception {
		return null;
	}

	protected T visit(AST.StringLiteral n) throws Exception {
		return null;
	}
}
