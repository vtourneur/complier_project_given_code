package Translate;

import java.util.ArrayList;
import java.util.List;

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

		public TranslateStatement(SAlgo.AST.TempVar.Builder tempVarBuilder, SAlgo.AST.Label.Builder labelBuilder) {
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

			return expression.store(n.variable.declaration.temp);
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.ExpressionStatement n) throws AlgoError.LocationError {
			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableDeclaration n) throws AlgoError.LocationError {
			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.IfThenElse n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult cond_expression = TranslateExpression.translate(n.cond, tempVarBuilder).get(tempVarBuilder);
			List<SAlgo.AST.Instruction> if_instructions = translateCode(n.if_code, tempVarBuilder, labelBuilder);
			List<SAlgo.AST.Instruction> else_instructions = translateCode(n.else_code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label if_label = labelBuilder.next();
			SAlgo.AST.Label else_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			instructions.addAll(cond_expression.instructions);
			instructions.add(new SAlgo.AST.ConditionalJump(cond_expression.argument, if_label, else_label));
			instructions.add(new SAlgo.AST.LabelDefinition(if_label));
			instructions.addAll(if_instructions);
			instructions.add(new SAlgo.AST.Jump(end_label));
			instructions.add(new SAlgo.AST.LabelDefinition(else_label));
			instructions.addAll(else_instructions);
			instructions.add(new SAlgo.AST.LabelDefinition(end_label));

			return instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.While n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult cond_expression = TranslateExpression.translate(n.cond, tempVarBuilder).get(tempVarBuilder);
			List<SAlgo.AST.Instruction> while_instructions = translateCode(n.code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label cond_label = labelBuilder.next();
			SAlgo.AST.Label loop_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			instructions.addAll(cond_expression.instructions);
			instructions.add(new SAlgo.AST.LabelDefinition(cond_label));
			instructions.addAll(cond_expression.instructions);
			instructions.add(new SAlgo.AST.ConditionalJump(cond_expression.argument, loop_label, end_label));
			instructions.add(new SAlgo.AST.LabelDefinition(loop_label));
			instructions.addAll(while_instructions);
			instructions.add(new SAlgo.AST.Jump(cond_label));
			instructions.add(new SAlgo.AST.LabelDefinition(end_label));

			return instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.Return n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult expression = TranslateExpression.translate(n.value, tempVarBuilder).get(tempVarBuilder);

			instructions.addAll(expression.instructions);
			instructions.add(new SAlgo.AST.Return(expression.argument));

			return instructions;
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

			for (Algo.AST.ExpressionNode argument : n.arguments) {
				TranslatedExpression.GetResult expression = visit(argument).get(tempVarBuilder);

				instructions.addAll(expression.instructions);
				arguments.add(expression.argument);
			}

			return new TranslatedExpression(instructions, new SAlgo.AST.FunctionCall(n.declaration.id, arguments));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.UnaryPlus n) throws AlgoError.LocationError {
			return visit(n.opd);
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.UnaryMinus n) throws AlgoError.LocationError {
			TranslatedExpression.GetResult expression = visit(n.opd).get(tempVarBuilder);

			if (n.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(expression.instructions, new SAlgo.AST.UMinusInt(expression.argument));
			} else if (n.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(expression.instructions, new SAlgo.AST.UMinusFloat(expression.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Addition n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_expression = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_expression = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_expression.instructions);
			instructions.addAll(right_expression.instructions);

			if (n.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.AddInt(left_expression.argument, right_expression.argument));
			} else if (n.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.AddFloat(left_expression.argument, right_expression.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Subtraction n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.SubInt(left_result.argument, right_result.argument));
			} else if (n.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.SubFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Multiplication n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.MultInt(left_result.argument, right_result.argument));
			} else if (n.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.MultFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.IntegerDivision n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			return new TranslatedExpression(instructions, new SAlgo.AST.DivInt(left_result.argument, right_result.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Modulo n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			return new TranslatedExpression(instructions, new SAlgo.AST.ModInt(left_result.argument, right_result.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FloatDivision n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			return new TranslatedExpression(instructions, new SAlgo.AST.DivFloat(left_result.argument, right_result.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.GreaterThan n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.GtInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.GtFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.GeInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.GeFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.LessThan n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.LtInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.LtFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.LessOrEqualThan n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.LeInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.LeFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Equal n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.BooleanType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.EqBool(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.EqInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.EqFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.NotEqual n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			if (n.left.type == Algo.AST.BooleanType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.NeqBool(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.IntegerType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.NeqInt(left_result.argument, right_result.argument));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				return new TranslatedExpression(instructions, new SAlgo.AST.NeqFloat(left_result.argument, right_result.argument));
			}

			return null;
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.And n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			return new TranslatedExpression(instructions, new SAlgo.AST.And(left_result.argument, right_result.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Or n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			TranslatedExpression.GetResult left_result = visit(n.left).get(tempVarBuilder);
			TranslatedExpression.GetResult right_result = visit(n.right).get(tempVarBuilder);

			instructions.addAll(left_result.instructions);
			instructions.addAll(right_result.instructions);

			return new TranslatedExpression(instructions, new SAlgo.AST.Or(left_result.argument, right_result.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.Not n) throws AlgoError.LocationError {
			TranslatedExpression.GetResult expression = visit(n.opd).get(tempVarBuilder);

			return new TranslatedExpression(expression.instructions, new SAlgo.AST.Not(expression.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.IntegerCast n) throws AlgoError.LocationError {
			TranslatedExpression.GetResult expression = visit(n.opd).get(tempVarBuilder);

			return new TranslatedExpression(expression.instructions, new SAlgo.AST.IntegerCast(expression.argument));
		}

		@Override
		protected TranslatedExpression visit(Algo.AST.FloatCast n) throws AlgoError.LocationError {
			TranslatedExpression.GetResult expression = visit(n.opd).get(tempVarBuilder);

			return new TranslatedExpression(expression.instructions, new SAlgo.AST.FloatCast(expression.argument));
		}
	}
}
