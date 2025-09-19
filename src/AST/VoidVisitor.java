package AST;

public abstract class VoidVisitor extends Visitor<Void> {

	@Override
	protected Void visit(AST.Algo n) throws Exception {
		visit(n.declarations);
		visit(n.function);

		return null;
	}

	@Override
	protected Void visit(AST.DeclarationList n) throws Exception {
		for (AST.Node declaration : n.declarations) {
			visit(declaration);
		}

		return null;
	}

	@Override
	protected Void visit(AST.Declaration n) throws Exception {
		visit(n.type);

		return null;
	}

	@Override
	protected Void visit(AST.Function n) throws Exception {
		visit(n.declarations);
		if (n.return_type != null) {
			visit(n.return_type);
		}
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.IntegerType n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.BooleanType n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.StringType n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.Code n) throws Exception {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	@Override
	protected Void visit(AST.ExpressionStatement n) throws Exception {
		visit(n.expr);

		return null;
	}

	@Override
	protected Void visit(AST.IfThenElse n) throws Exception {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	@Override
	protected Void visit(AST.While n) throws Exception {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.For n) throws Exception {
		visit(n.first);
		visit(n.last);
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.Assign n) throws Exception {
		visit(n.lvalue);
		visit(n.value);

		return null;
	}

	@Override
	protected Void visit(AST.Return n) throws Exception {
		visit(n.value);

		return null;
	}

	@Override
	protected Void visit(AST.UPlus n) throws Exception {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.UMinus n) throws Exception {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.Add n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Sub n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Mult n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Div n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Sup n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.SupEq n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Inf n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.InfEq n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Equal n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.NotEqual n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.And n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Or n) throws Exception {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Not n) throws Exception {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.FunCall n) throws Exception {
		for (AST.Node expr : n.args) {
			visit(expr);
		}

		return null;
	}

	@Override
	protected Void visit(AST.BooleanLiteral n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.IntegerLiteral n) throws Exception {
		return null;
	}

	@Override
	protected Void visit(AST.StringLiteral n) throws Exception {
		return null;
	}
}
