package Bind;

import AST.*;

public class Errors {

	public static class UndeclaredFunction extends AlgoError.Error {
		private AST.FunctionCall function_call;

		public UndeclaredFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		protected String message() {
			return "Function \"" + function_call.id + "\" undeclared.";
		}
	}

	public static class UndeclaredVariable extends AlgoError.Error {
		private AST.Variable variable;

		public UndeclaredVariable(AST.Variable variable) {
			super(variable.location);

			this.variable = variable;
		}

		protected String message() {
			return "Variable \"" + variable + "\" undeclared.";
		}
	}

	public static class FunctionRedeclaration extends AlgoError.Error {
		private AST.FunctionDeclaration declaration;

		public FunctionRedeclaration(AST.FunctionDeclaration declaration) {
			super(declaration.location);

			this.declaration = declaration;
		}

		protected String message() {
			return "Redeclaration of function \"" + declaration.id + "\".";
		}
	}

	public static class VariableRedeclarationInSameScope extends AlgoError.Error {
		private AST.VariableDeclaration declaration;

		public VariableRedeclarationInSameScope(AST.VariableDeclaration declaration) {
			super(declaration.location);

			this.declaration = declaration;
		}

		protected String message() {
			return "Redeclaration of variable \"" + declaration.id + "\" in the same scope.";
		}
	}
}
