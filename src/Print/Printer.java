package Print;

import AST.AST;
import AST.Visitor;

public abstract class Printer extends Visitor<String> {

	protected int indent;

	private static final int step = 2;

	protected abstract String indent(AST.Node node) throws AlgoError.LocationError;

	public String print(AST.Node node) throws AlgoError.LocationError {
		return visit(node);
	}

	protected Printer(int indent) {
		this.indent = indent;
	}

	protected String spaces() {
		return " ".repeat(indent * step);
	}

	protected String step() {
		return " ".repeat(step);
	}
}
