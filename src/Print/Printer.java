package Print;

import Algo.AST;
import Algo.Visitor;

public abstract class Printer extends Visitor<String> {

	protected int indent;

	private static final int step = 2;

	protected Printer(int indent) {
		this.indent = indent;
	}

	protected Printer() {
		this.indent = 0;
	}

	protected abstract Printer create(int indent);

	protected String indent(AST.Node node) throws AlgoError.LocationError {
		Printer printer = create(indent + 1);
		return printer.visit(node);
	}

	public String print(AST.Node node) throws AlgoError.LocationError {
		return visit(node);
	}

	protected String spaces() {
		return " ".repeat(indent * step);
	}

	protected String step() {
		return " ".repeat(step);
	}
}
