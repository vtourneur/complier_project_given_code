package AlgoError;

import org.antlr.v4.runtime.ParserRuleContext;

public class Location {
	public String filename;

	public int start_line;
	public int start_column;

	public int end_line;
	public int end_column;

	public Location(ParserRuleContext ctx) {
		this.filename = ctx.getStart().getInputStream().getSourceName();

		this.start_line = ctx.start.getLine();
		this.start_column = ctx.start.getCharPositionInLine();

		this.end_line = ctx.stop.getLine();
		this.end_column = ctx.stop.getCharPositionInLine();
	}

	public String toString() {
		return filename + ":" + start_line + ":" + start_column;
	}
}
