package AST;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) {
		return n.accept(this);
	}

	protected abstract T visit(AST.Algo n);
	protected abstract T visit(AST.DeclarationList n);
	protected abstract T visit(AST.Declaration n);
	protected abstract T visit(AST.Function n);
	protected abstract T visit(AST.IntegerType n);
	protected abstract T visit(AST.BooleanType n);
	protected abstract T visit(AST.StringType n);
	protected abstract T visit(AST.Code n);
	protected abstract T visit(AST.ExpressionStatement n);
	protected abstract T visit(AST.IfThenElse n);
	protected abstract T visit(AST.While n);
	protected abstract T visit(AST.For n);
	protected abstract T visit(AST.Assign n);
	protected abstract T visit(AST.Return n);
	protected abstract T visit(AST.UPlus n);
	protected abstract T visit(AST.UMinus n);
	protected abstract T visit(AST.Add n);
	protected abstract T visit(AST.Sub n);
	protected abstract T visit(AST.Mult n);
	protected abstract T visit(AST.Div n);
	protected abstract T visit(AST.Sup n);
	protected abstract T visit(AST.SupEq n);
	protected abstract T visit(AST.Inf n);
	protected abstract T visit(AST.InfEq n);
	protected abstract T visit(AST.Equal n);
	protected abstract T visit(AST.NotEqual n);
	protected abstract T visit(AST.And n);
	protected abstract T visit(AST.Or n);
	protected abstract T visit(AST.Not n);
	protected abstract T visit(AST.Variable n);
	protected abstract T visit(AST.FunCall n);
	protected abstract T visit(AST.IntegerLiteral n);
	protected abstract T visit(AST.StringLiteral n);
}
