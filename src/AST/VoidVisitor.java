package AST;

public abstract class VoidVisitor extends Visitor<Void> {

	@Override
	protected Void visit(AST.Algo n) {
		visit(n.declarations);
		visit(n.function);

		return null;
	}

	@Override
	protected Void visit(AST.DeclarationList n) {
		for (AST.Node declaration : n.declarations) {
			visit(declaration);
		}

		return null;
	}

	@Override
	protected Void visit(AST.Declaration n) {
		visit(n.type);

		return null;
	}

	@Override
	protected Void visit(AST.Function n) {
		visit(n.declarations);
		if (n.return_type != null) {
			visit(n.return_type);
		}
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.IntegerType n) {
		return null;
	}

	@Override
	protected Void visit(AST.BooleanType n) {
		return null;
	}

	@Override
	protected Void visit(AST.StringType n) {
		return null;
	}

	@Override
	protected Void visit(AST.Code n) {
		for (AST.Node stat : n.statements) {
			visit(stat);
		}

		return null;
	}

	@Override
	protected Void visit(AST.ExpressionStatement n) {
		visit(n.expr);

		return null;
	}

	@Override
	protected Void visit(AST.IfThenElse n) {
		visit(n.cond);
		visit(n.if_code);
		visit(n.else_code);

		return null;
	}

	@Override
	protected Void visit(AST.While n) {
		visit(n.cond);
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.For n) {
		visit(n.first);
		visit(n.last);
		visit(n.code);

		return null;
	}

	@Override
	protected Void visit(AST.Assign n) {
		visit(n.value);

		return null;
	}

	@Override
	protected Void visit(AST.Return n) {
		visit(n.value);

		return null;
	}

	@Override
	protected Void visit(AST.UPlus n) {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.UMinus n) {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.Add n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Sub n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Mult n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Div n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Sup n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.SupEq n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Inf n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.InfEq n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Equal n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.NotEqual n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.And n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Or n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	@Override
	protected Void visit(AST.Not n) {
		visit(n.opd);

		return null;
	}

	@Override
	protected Void visit(AST.Variable n) {
		return null;
	}

	@Override
	protected Void visit(AST.FunCall n) {
		for (AST.Node expr : n.args) {
			visit(expr);
		}

		return null;
	}

	@Override
	protected Void visit(AST.IntegerLiteral n) {
		return null;
	}

	@Override
	protected Void visit(AST.StringLiteral n) {
		return null;
	}
}
