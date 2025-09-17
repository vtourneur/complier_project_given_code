package Parse;

import org.antlr.v4.runtime.*;

public class Errors {

	public static class ErrorListener extends BaseErrorListener {

		@Override
		public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
			throw new SyntaxError(new AlgoError.Location(recognizer.getInputStream().getSourceName(), line, charPositionInLine), msg);
		}
	}

	public static class SyntaxError extends AlgoError.LocationError {

		String message;

		public SyntaxError(AlgoError.Location location, String message) {
			super(location);

			this.message = message;
		}

		public String getMessage() {
			return message;
		}
	}
}
