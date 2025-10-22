package AlgoError;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;

public class Location {
	public String filename;

	public int start_line;
	public int start_column;

	public int end_line;
	public int end_column;

	public Location(ParserRuleContext ctx) {
		this.filename = ctx.start.getInputStream().getSourceName();

		this.start_line = ctx.start.getLine();
		this.start_column = ctx.start.getCharPositionInLine();

		this.end_line = ctx.stop.getLine();
		this.end_column = ctx.stop.getCharPositionInLine() + ctx.stop.getText().length();
	}

	public Location(TerminalNode node) {
		Token tok = node.getSymbol();

		this.filename = tok.getInputStream().getSourceName();

		this.start_line = tok.getLine();
		this.start_column = tok.getCharPositionInLine();

		this.end_line = tok.getLine();
		this.end_column = tok.getCharPositionInLine() + tok.getText().length();
	}

	public Location(String filename, int line, int charPositionInLine) {
		this.filename = filename;
		this.start_line = line;
		this.start_column = charPositionInLine;
	}

	public String toString() {
		return filename + ":" + start_line + ":" + start_column;
	}
}
