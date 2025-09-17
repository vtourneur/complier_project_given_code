package SAlgo;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) {
		return n.accept(this);
	}

	protected abstract T visit(AST.Program n);
	protected abstract T visit(AST.Function n);

	// TODO
}
