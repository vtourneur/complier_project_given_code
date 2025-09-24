package Bind;

import Algo.AST;

public class Errors {

	public static class UndeclaredFunction extends AlgoError.LocationError {
		private AST.FunctionCall function_call;

		public UndeclaredFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		public String getMessage() {
			return "Function \"" + function_call.id + "\" undeclared.";
		}
	}

	public static class UndeclaredVariable extends AlgoError.LocationError {
		private AST.Variable variable;

		public UndeclaredVariable(AST.Variable variable) {
			super(variable.location);

			this.variable = variable;
		}

		public String getMessage() {
			return "Variable \"" + variable + "\" undeclared.";
		}
	}

	public static class FunctionRedeclaration extends AlgoError.LocationError {
		private AST.FunctionDeclaration declaration;

		public FunctionRedeclaration(AST.FunctionDeclaration declaration) {
			super(declaration.location);

			this.declaration = declaration;
		}

		public String getMessage() {
			return "Redeclaration of function \"" + declaration.id + "\".";
		}
	}

	public static class VariableRedeclarationInSameScope extends AlgoError.LocationError {
		private AST.VariableDeclaration declaration;

		public VariableRedeclarationInSameScope(AST.VariableDeclaration declaration) {
			super(declaration.location);

			this.declaration = declaration;
		}

		public String getMessage() {
			return "Redeclaration of variable \"" + declaration.id + "\" in the same scope.";
		}
	}

	public static class ReturnInVoidFunction extends AlgoError.LocationError {
		private AST.Return return_;

		public ReturnInVoidFunction(AST.Return return_) {
			super(return_.location);

			this.return_ = return_;
		}

		public String getMessage() {
			return "Invalid return in function \"" + return_.function.id + "\" of type \"vide\"";
		}
	}
}
