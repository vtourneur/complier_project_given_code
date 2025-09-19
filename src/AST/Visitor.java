package AST;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) throws Exception {
		return n.accept(this);
	}

	protected abstract T visit(AST.Algo n) throws Exception;
	protected abstract T visit(AST.DeclarationList n) throws Exception;
	protected abstract T visit(AST.Declaration n) throws Exception;
	protected abstract T visit(AST.Function n) throws Exception;
	protected abstract T visit(AST.IntegerType n) throws Exception;
	protected abstract T visit(AST.BooleanType n) throws Exception;
	protected abstract T visit(AST.StringType n) throws Exception;
	protected abstract T visit(AST.Code n) throws Exception;
	protected abstract T visit(AST.ExpressionStatement n) throws Exception;
	protected abstract T visit(AST.IfThenElse n) throws Exception;
	protected abstract T visit(AST.While n) throws Exception;
	protected abstract T visit(AST.For n) throws Exception;
	protected abstract T visit(AST.Assign n) throws Exception;
	protected abstract T visit(AST.Return n) throws Exception;
	protected abstract T visit(AST.UPlus n) throws Exception;
	protected abstract T visit(AST.UMinus n) throws Exception;
	protected abstract T visit(AST.Add n) throws Exception;
	protected abstract T visit(AST.Sub n) throws Exception;
	protected abstract T visit(AST.Mult n) throws Exception;
	protected abstract T visit(AST.Div n) throws Exception;
	protected abstract T visit(AST.Sup n) throws Exception;
	protected abstract T visit(AST.SupEq n) throws Exception;
	protected abstract T visit(AST.Inf n) throws Exception;
	protected abstract T visit(AST.InfEq n) throws Exception;
	protected abstract T visit(AST.Equal n) throws Exception;
	protected abstract T visit(AST.NotEqual n) throws Exception;
	protected abstract T visit(AST.And n) throws Exception;
	protected abstract T visit(AST.Or n) throws Exception;
	protected abstract T visit(AST.Not n) throws Exception;
	protected abstract T visit(AST.Variable n) throws Exception;
	protected abstract T visit(AST.FunCall n) throws Exception;
	protected abstract T visit(AST.IntegerLiteral n) throws Exception;
	protected abstract T visit(AST.BooleanLiteral n) throws Exception;
	protected abstract T visit(AST.StringLiteral n) throws Exception;
}
