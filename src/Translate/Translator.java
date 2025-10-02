package Translate;

import java.util.ArrayList;
import java.util.List;

import SAlgo.AST.TempVar.Builder;

public abstract class Translator {

	public static SAlgo.AST.Program translate(Algo.AST.Algo n) throws AlgoError.LocationError {
		return TranslateAlgo.translate(n);
	}

	private static class TranslateAlgo extends Algo.Visitor<SAlgo.AST.Program> {

		private static SAlgo.AST.Program translate(Algo.AST.Algo n) throws AlgoError.LocationError {
			TranslateAlgo translator = new TranslateAlgo();

			return translator.visit(n);
		}

		@Override
		protected SAlgo.AST.Program visit(Algo.AST.Algo n) throws AlgoError.LocationError {
			List<SAlgo.AST.Function> functions = new ArrayList<SAlgo.AST.Function>();

			for (Algo.AST.FunctionDeclaration function : n.functions) {
				functions.add(TranslateFunction.translate(function));
			}

			return new SAlgo.AST.Program(functions);
		}
	}

	private static class TranslateFunction extends Algo.Visitor<SAlgo.AST.Function> {

		private static SAlgo.AST.Function translate(Algo.AST.FunctionDeclaration n) throws AlgoError.LocationError {
			TranslateFunction translator = new TranslateFunction();

			return translator.visit(n);
		}

		@Override
		protected SAlgo.AST.Function visit(Algo.AST.FunctionDeclaration n) throws AlgoError.LocationError {
			
			List<SAlgo.AST.Instruction> instructions = translateCode(n.code, n.tempVarBuilder, n.labelBuilder);
			return new SAlgo.AST.Function(n.id, instructions);
		}
	}

	private static List<SAlgo.AST.Instruction> translateCode(Algo.AST.Code n, SAlgo.AST.TempVar.Builder tempVarBuilder, SAlgo.AST.Label.Builder labelBuilder) throws AlgoError.LocationError {
		List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

		for (Algo.AST.StatementNode statement : n.statements) {
			instructions.addAll(TranslateStatement.translate(statement, tempVarBuilder, labelBuilder));
		}

		return instructions;
	}

	private static class TranslateStatement extends Algo.Visitor<List<SAlgo.AST.Instruction>> {

		private SAlgo.AST.TempVar.Builder tempVarBuilder;
		private SAlgo.AST.Label.Builder labelBuilder;

		public TranslateStatement(Builder tempVarBuilder, SAlgo.AST.Label.Builder labelBuilder) {
			this.tempVarBuilder = tempVarBuilder;
			this.labelBuilder = labelBuilder;
		}

		private static List<SAlgo.AST.Instruction> translate(Algo.AST.StatementNode n, SAlgo.AST.TempVar.Builder tempVarBuilder, SAlgo.AST.Label.Builder labelBuilder) throws AlgoError.LocationError {
			TranslateStatement translator = new TranslateStatement(tempVarBuilder, labelBuilder);

			return translator.visit(n);
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableAssignation n) throws AlgoError.LocationError {
			TranslatedExpression expression = TranslateExpression.translate(n.value, tempVarBuilder);

			expression.instructions.add(new SAlgo.AST.Assignation(n.variable.declaration.temp, expression.result));

			return expression.instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.ExpressionStatement n) throws AlgoError.LocationError {
			TranslatedExpression expression = TranslateExpression.translate(n.expression, tempVarBuilder);

			return expression.instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableDeclaration n) throws AlgoError.LocationError {
			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.IfThenElse n) throws AlgoError.LocationError {
			TranslatedExpression cond_expression = TranslateExpression.translate(n.cond, tempVarBuilder);

			List<SAlgo.AST.Instruction> if_instructions = translateCode(n.if_code, tempVarBuilder, labelBuilder);
			List<SAlgo.AST.Instruction> else_instructions = translateCode(n.else_code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label if_label = labelBuilder.next();
			SAlgo.AST.Label else_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			cond_expression.instructions.add(new SAlgo.AST.ConditionalJump(cond_expression.result, if_label, else_label));
			cond_expression.instructions.add(new SAlgo.AST.LabelDefinition(if_label));
			cond_expression.instructions.addAll(if_instructions);
			cond_expression.instructions.add(new SAlgo.AST.Jump(end_label));
			cond_expression.instructions.add(new SAlgo.AST.LabelDefinition(else_label));
			cond_expression.instructions.addAll(else_instructions);
			cond_expression.instructions.add(new SAlgo.AST.LabelDefinition(end_label));

			return cond_expression.instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.While n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();
			TranslatedExpression cond_expression = TranslateExpression.translate(n.cond, tempVarBuilder);

			List<SAlgo.AST.Instruction> while_instructions = translateCode(n.code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label cond_label = labelBuilder.next();
			SAlgo.AST.Label loop_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			instructions.add(new SAlgo.AST.LabelDefinition(cond_label));
			instructions.addAll(cond_expression.instructions);
			instructions.add(new SAlgo.AST.ConditionalJump(cond_expression.result, loop_label, end_label));
			instructions.add(new SAlgo.AST.LabelDefinition(loop_label));
			instructions.addAll(while_instructions);
			instructions.add(new SAlgo.AST.Jump(cond_label));
			instructions.add(new SAlgo.AST.LabelDefinition(end_label));

			return instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.Return n) throws AlgoError.LocationError {
			TranslatedExpression expression = TranslateExpression.translate(n.value, tempVarBuilder);

			expression.instructions.add(new SAlgo.AST.Return(expression.result));

			return expression.instructions;
		}
	}

	private static class TranslateExpression extends Algo.Visitor<TranslatedExpression> {

		private SAlgo.AST.TempVar.Builder tempVarBuilder;

		private TranslateExpression(SAlgo.AST.TempVar.Builder tempVarBuilder) {
			this.tempVarBuilder = tempVarBuilder;
		}

		private static TranslatedExpression translate(Algo.AST.ExpressionNode n, SAlgo.AST.TempVar.Builder tempVarBuilder) throws AlgoError.LocationError {
			TranslateExpression translator = new TranslateExpression(tempVarBuilder);

			return translator.visit(n);
		}

		private SAlgo.AST.Argument getReusableTemp(TranslatedExpression expression) {
			if (expression.reusable) {
				return expression.result;
			} else {
				return tempVarBuilder.next();
			}
		}

		private SAlgo.AST.Argument getReusableTemp(TranslatedExpression expression1, TranslatedExpression expression2) {
			if (expression1.reusable) {
				return expression1.result;
			} else if (expression2.reusable) {
				return expression2.result;
			} else {
				return tempVarBuilder.next();
			}
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.IntegerLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new TranslatedExpression(instructions, new SAlgo.AST.IntegerLiteral(n.value));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.BooleanLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new TranslatedExpression(instructions, new SAlgo.AST.BooleanLiteral(n.value));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FloatLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new TranslatedExpression(instructions, new SAlgo.AST.FloatLiteral(n.value));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Variable n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new TranslatedExpression(instructions, n.declaration.temp);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FunctionCall n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			List<SAlgo.AST.Argument> arguments = new ArrayList<SAlgo.AST.Argument>();

			SAlgo.AST.Argument temp = null;
			for (Algo.AST.ExpressionNode argument : n.arguments) {
				TranslatedExpression argument_expression = visit(argument);
				instructions.addAll(argument_expression.instructions);
				arguments.add(argument_expression.result);
				if (argument_expression.reusable) {
					temp = argument_expression.result;
				}
			}

			if (temp == null) {
				temp = tempVarBuilder.next();
			}
			instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.FunctionCall(n.declaration.id, arguments)));

			return new TranslatedExpression(instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.UnaryPlus n) throws AlgoError.LocationError {
			return visit(n.opd);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.UnaryMinus n) throws AlgoError.LocationError {
			TranslatedExpression expression = visit(n.opd);

			SAlgo.AST.Argument temp = getReusableTemp(expression);
			if (n.type == Algo.AST.IntegerType.get()) {
				expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.UMinusInt(expression.result)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.UMinusFloat(expression.result)));
			}

			return new TranslatedExpression(expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Addition n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.AddInt(left_expression.result, right_expression.result)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.AddFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Subtraction n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.SubInt(left_expression.result, right_expression.result)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.SubFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Multiplication n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.MultInt(left_expression.result, right_expression.result)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.MultFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.IntegerDivision n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.DivInt(left_expression.result, right_expression.result)));

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Modulo n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.ModInt(left_expression.result, right_expression.result)));

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FloatDivision n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.DivFloat(left_expression.result, right_expression.result)));

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.GreaterThan n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GtInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GtFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GeInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GeFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.LessThan n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LtInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LtFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.LessOrEqualThan n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LeInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LeFloat(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Equal n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqFloat(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.BooleanType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqBool(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.NotEqual n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			if (n.left.type == Algo.AST.IntegerType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqInt(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqFloat(left_expression.result, right_expression.result)));
			} else if (n.left.type == Algo.AST.BooleanType.get()) {
				left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqBool(left_expression.result, right_expression.result)));
			}

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.And n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.And(left_expression.result, right_expression.result)));

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Or n) throws AlgoError.LocationError {
			TranslatedExpression left_expression = visit(n.left);
			TranslatedExpression right_expression = visit(n.right);

			left_expression.instructions.addAll(right_expression.instructions);
			SAlgo.AST.Argument temp = getReusableTemp(left_expression, right_expression);
			left_expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.Or(left_expression.result, right_expression.result)));

			return new TranslatedExpression(left_expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Not n) throws AlgoError.LocationError {
			TranslatedExpression expression = visit(n.opd);

			SAlgo.AST.Argument temp = getReusableTemp(expression);
			expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.Not(expression.result)));

			return new TranslatedExpression(expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.IntegerCast n) throws AlgoError.LocationError {
			TranslatedExpression expression = visit(n.opd);

			SAlgo.AST.Argument temp = getReusableTemp(expression);
			expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.IntegerCast(expression.result)));

			return new TranslatedExpression(expression.instructions, temp, true);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FloatCast n) throws AlgoError.LocationError {
			TranslatedExpression expression = visit(n.opd);

			SAlgo.AST.Argument temp = getReusableTemp(expression);
			expression.instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.FloatCast(expression.result)));

			return new TranslatedExpression(expression.instructions, temp, true);
		}
	}
}
