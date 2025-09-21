package Typecheck;

import AST.AST;

public class Errors {

	public static class TooManyArgumentsFunction extends AlgoError.LocationError {
		private AST.FunctionCall function_call;

		public TooManyArgumentsFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		public String getMessage() {
			return "Too many arguments for function \"" + function_call.id + "\"";
		}
	}

	public static class NotEnoughArgumentsFunction extends AlgoError.LocationError {
		private AST.FunctionCall function_call;

		public NotEnoughArgumentsFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		public String getMessage() {
			return "Not enough arguments for function \"" + function_call.id + "\"";
		}
	}

	public static class InvalidTypeFunctionArgument extends AlgoError.LocationError {
		private AST.FunctionCall function_call;
		private AST.ExpressionNode argument;
		private int argument_number;

		public InvalidTypeFunctionArgument(AST.FunctionCall function_call, AST.ExpressionNode argument, int argument_number) {
			super(argument.location);

			this.function_call = function_call;
			this.argument = argument;
			this.argument_number = argument_number;
		}

		public String getMessage() {
			return "Invalid type for argument " + (argument_number + 1) + " of function \"" + function_call.id + "\": " + argument.type + " (expecting " + function_call.declaration.arguments.declarations.get(argument_number).type + ")";
		}
	}

	public static class InvalidTypeUOp extends AlgoError.LocationError {
		private AST.TypeNode opd_type;
		private String op;

		public InvalidTypeUOp(AST.ExpressionNode expression, AST.TypeNode opd_type, String op) {
			super(expression.location);

			this.opd_type = opd_type;
			this.op = op;
		}

		public String getMessage() {
			return "Incompatible type for operator '" + op + "': " + opd_type;
		}
	}

	public static class InvalidTypeOp extends AlgoError.LocationError {
		private AST.TypeNode left_type;
		private AST.TypeNode right_type;
		private String op;

		public InvalidTypeOp(AST.ExpressionNode expression, AST.TypeNode left_type, AST.TypeNode right_type, String op) {
			super(expression.location);

			this.left_type = left_type;
			this.right_type = right_type;
			this.op = op;
		}

		public String getMessage() {
			return "Incompatibles types for operator '" + op + "': " + left_type + " and " + right_type;
		}
	}

	public static class InvalidTypeVariableAssignation extends AlgoError.LocationError {
		private AST.VariableAssignation assignation;

		public InvalidTypeVariableAssignation(AST.VariableAssignation assignation) {
			super(assignation.location);

			this.assignation = assignation;
		}

		public String getMessage() {
			return "Invalid type for assignation of variable \"" + assignation.variable +"\": " + assignation.value.type + " (expecting " + assignation.variable.declaration.type + ")";
		}
	}
}
