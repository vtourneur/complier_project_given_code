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

	public static class FunctionRedefinition extends AlgoError.LocationError {
		private AST.FunctionDefinition definition;

		public FunctionRedefinition(AST.FunctionDefinition definition) {
			super(definition.location);

			this.definition = definition;
		}

		public String getMessage() {
			return "Redefinition of function \"" + definition.id + "\".";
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
}
