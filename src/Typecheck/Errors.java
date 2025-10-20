package Typecheck;

import Algo.AST;

public class Errors {

	public static class TooManyArgumentsFunction extends AlgoError.LocationError {
		private AST.FunctionCall function_call;

		public TooManyArgumentsFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		public String getMessage() {
			return "too many arguments for function \"" + function_call.id + "\"";
		}
	}

	public static class NotEnoughArgumentsFunction extends AlgoError.LocationError {
		private AST.FunctionCall function_call;

		public NotEnoughArgumentsFunction(AST.FunctionCall function_call) {
			super(function_call.location);

			this.function_call = function_call;
		}

		public String getMessage() {
			return "not enough arguments for function \"" + function_call.id + "\"";
		}
	}

	public static class InvalidTypeFunctionArgument extends AlgoError.LocationError {
		private AST.FunctionCall function_call;
		private AST.Expression argument;
		private int argument_number;

		public InvalidTypeFunctionArgument(AST.FunctionCall function_call, AST.Expression argument, int argument_number) {
			super(argument.location);

			this.function_call = function_call;
			this.argument = argument;
			this.argument_number = argument_number;
		}

		public String getMessage() {
			return "invalid type for argument " + (argument_number + 1) + " of function \"" + function_call.id + "\": " + argument.type + " (expecting " + function_call.declaration.arguments.get(argument_number).type + ")";
		}
	}

	public static class InvalidTypeUnaryOp extends AlgoError.LocationError {
		private AST.Type opd_type;
		private String op;

		public InvalidTypeUnaryOp(AST.Expression expression, AST.Type opd_type, String op) {
			super(expression.location);

			this.opd_type = opd_type;
			this.op = op;
		}

		public String getMessage() {
			return "incompatible type for operator '" + op + "': " + opd_type;
		}
	}

	public static class InvalidTypeOp extends AlgoError.LocationError {
		private AST.Type left_type;
		private AST.Type right_type;
		private String op;

		public InvalidTypeOp(AST.Expression expression, AST.Type left_type, AST.Type right_type, String op) {
			super(expression.location);

			this.left_type = left_type;
			this.right_type = right_type;
			this.op = op;
		}

		public String getMessage() {
			return "incompatibles types for operator '" + op + "': " + left_type + " and " + right_type;
		}
	}

	public static class InvalidTypeVariableAssignation extends AlgoError.LocationError {
		private AST.VariableAssignation assignation;

		public InvalidTypeVariableAssignation(AST.VariableAssignation assignation) {
			super(assignation.location);

			this.assignation = assignation;
		}

		public String getMessage() {
			return "invalid type for assignation of variable \"" + assignation.variable +"\": " + assignation.value.type + " (expecting " + assignation.variable.declaration.type + ")";
		}
	}

	public static class InvalidTypeReturn extends AlgoError.LocationError {
		private AST.Return return_;

		public InvalidTypeReturn(AST.Return return_) {
			super(return_.location);

			this.return_ = return_;
		}

		public String getMessage() {
			return "invalid type for return of function \"" + return_.function.id +"\": " + return_.value.type + " (expecting " + return_.function.return_type + ")";
		}
	}
}
