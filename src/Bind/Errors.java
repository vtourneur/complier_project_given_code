package Bind;

import Algo.AST;

public class Errors {

	public static class UndeclaredVariable extends AlgoError.LocationError {
		private AST.Variable variable;

		public UndeclaredVariable(AST.Variable variable) {
			super(variable.location);

			this.variable = variable;
		}

		public String getMessage() {
			return "variable \"" + variable + "\" undeclared";
		}
	}

	// TODO
}
