package SAlgo;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) {
		return n.accept(this);
	}

	protected abstract T visit(AST.Program n);
	protected abstract T visit(AST.Function n);
	protected abstract T visit(AST.Assignation n);
	protected abstract T visit(AST.Label n);
	protected abstract T visit(AST.LabelDefinition n);
	protected abstract T visit(AST.Jump n);
	protected abstract T visit(AST.ConditionalJump n);
	protected abstract T visit(AST.Return n);
	protected abstract T visit(AST.AddInt n);
	protected abstract T visit(AST.MultInt n);
	protected abstract T visit(AST.SubInt n);
	protected abstract T visit(AST.DivInt n);
	protected abstract T visit(AST.ModInt n);
	protected abstract T visit(AST.AddFloat n);
	protected abstract T visit(AST.SubFloat n);
	protected abstract T visit(AST.MultFloat n);
	protected abstract T visit(AST.DivFloat n);
	protected abstract T visit(AST.LeInt n);
	protected abstract T visit(AST.LtInt n);
	protected abstract T visit(AST.GeInt n);
	protected abstract T visit(AST.GtInt n);
	protected abstract T visit(AST.EqInt n);
	protected abstract T visit(AST.NeqInt n);
	protected abstract T visit(AST.LeFloat n);
	protected abstract T visit(AST.LtFloat n);
	protected abstract T visit(AST.GeFloat n);
	protected abstract T visit(AST.GtFloat n);
	protected abstract T visit(AST.EqFloat n);
	protected abstract T visit(AST.NeqFloat n);
	protected abstract T visit(AST.EqBool n);
	protected abstract T visit(AST.NeqBool n);
	protected abstract T visit(AST.Or n);
	protected abstract T visit(AST.And n);
	protected abstract T visit(AST.UMinusInt n);
	protected abstract T visit(AST.UMinusFloat n);
	protected abstract T visit(AST.Not n);
	protected abstract T visit(AST.FloatCast n);
	protected abstract T visit(AST.IntegerCast n);
	protected abstract T visit(AST.FunctionCall n);
	protected abstract T visit(AST.TempVar n);
	protected abstract T visit(AST.IntegerLiteral n);
	protected abstract T visit(AST.FloatLiteral n);
	protected abstract T visit(AST.BooleanLiteral n);
}
