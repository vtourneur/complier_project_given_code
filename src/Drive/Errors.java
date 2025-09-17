package Drive;

public class Errors {

	public static class InvalidOption extends AlgoError.Error {
		private String option;

		public InvalidOption(String option) {
			this.option = option;
		}

		public String getMessage() {
			return "invalid option \"" + option + "\"";
		}
	}

	public static class CantOpenFile extends AlgoError.Error {
		private String file;

		public CantOpenFile(String file) {
			this.file = file;
		}

		public String getMessage() {
			return "can't open file \"" + file + "\"";
		}
	}

	public static class OptionUsedTwice extends AlgoError.Error {
		private String option;

		public OptionUsedTwice(String option) {
			this.option = option;
		}

		public String getMessage() {
			return "option \"" + option + "\" used twice";
		}
	}

	public static class OptionMissingArgument extends AlgoError.Error {
		private String option;

		public OptionMissingArgument(String option) {
			this.option = option;
		}

		public String getMessage() {
			return "option \"" + option + "\" needs an argument";
		}
	}

	public static class MissingInputFile extends AlgoError.Error {
		public String getMessage() {
			return "missing input file";
		}
	}

	public static class MultipleInputFiles extends AlgoError.Error {
		public String getMessage() {
			return "multiple input files";
		}
	}
}
