package Translate;

import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.misc.Pair;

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
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = TranslateExpression.translate(n.value, tempVarBuilder);

			instructions.a.add(new SAlgo.AST.Assignation(n.variable.declaration.temp, instructions.b));

			return instructions.a;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.ExpressionStatement n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = TranslateExpression.translate(n.expression, tempVarBuilder);

			return instructions.a;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableDeclaration n) throws AlgoError.LocationError {
			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.IfThenElse n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> cond_instructions = TranslateExpression.translate(n.cond, tempVarBuilder);

			List<SAlgo.AST.Instruction> if_instructions = translateCode(n.if_code, tempVarBuilder, labelBuilder);
			List<SAlgo.AST.Instruction> else_instructions = translateCode(n.else_code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label if_label = labelBuilder.next();
			SAlgo.AST.Label else_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			cond_instructions.a.add(new SAlgo.AST.ConditionalJump(cond_instructions.b, if_label, else_label));
			cond_instructions.a.add(new SAlgo.AST.LabelDefinition(if_label));
			cond_instructions.a.addAll(if_instructions);
			cond_instructions.a.add(new SAlgo.AST.Jump(end_label));
			cond_instructions.a.add(new SAlgo.AST.LabelDefinition(else_label));
			cond_instructions.a.addAll(else_instructions);
			cond_instructions.a.add(new SAlgo.AST.LabelDefinition(end_label));

			return cond_instructions.a;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.While n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> cond_instructions = TranslateExpression.translate(n.cond, tempVarBuilder);

			List<SAlgo.AST.Instruction> while_instructions = translateCode(n.code, tempVarBuilder, labelBuilder);

			SAlgo.AST.Label cond_label = labelBuilder.next();
			SAlgo.AST.Label loop_label = labelBuilder.next();
			SAlgo.AST.Label end_label = labelBuilder.next();

			instructions.add(new SAlgo.AST.LabelDefinition(cond_label));
			instructions.addAll(cond_instructions.a);
			instructions.add(new SAlgo.AST.ConditionalJump(cond_instructions.b, loop_label, end_label));
			instructions.add(new SAlgo.AST.LabelDefinition(loop_label));
			instructions.addAll(while_instructions);
			instructions.add(new SAlgo.AST.Jump(cond_label));
			instructions.add(new SAlgo.AST.LabelDefinition(end_label));

			return instructions;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.Return n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = TranslateExpression.translate(n.value, tempVarBuilder);

			instructions.a.add(new SAlgo.AST.Return(instructions.b));

			return instructions.a;
		}
	}

	private static class TranslateExpression extends Algo.Visitor<Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>> {

		private SAlgo.AST.TempVar.Builder tempVarBuilder;

		private TranslateExpression(SAlgo.AST.TempVar.Builder tempVarBuilder) {
			this.tempVarBuilder = tempVarBuilder;
		}

		private static Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> translate(Algo.AST.ExpressionNode n, SAlgo.AST.TempVar.Builder tempVarBuilder) throws AlgoError.LocationError {
			TranslateExpression translator = new TranslateExpression(tempVarBuilder);

			return translator.visit(n);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.IntegerLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions, new SAlgo.AST.IntegerLiteral(n.value));
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.BooleanLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions, new SAlgo.AST.BooleanLiteral(n.value));
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.FloatLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();


			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions, new SAlgo.AST.FloatLiteral(n.value));
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Variable n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions, n.declaration.temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.FunctionCall n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			List<SAlgo.AST.Argument> arguments = new ArrayList<SAlgo.AST.Argument>();

			for (Algo.AST.ExpressionNode argument : n.arguments) {
				Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> argument_instructions = visit(argument);
				instructions.addAll(argument_instructions.a);
				arguments.add(argument_instructions.b);
			}

			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.FunctionCall(n.declaration.id, arguments)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.UnaryPlus n) throws AlgoError.LocationError {
			return visit(n.opd);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.UnaryMinus n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = visit(n.opd);

			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.type == Algo.AST.IntegerType.get()) {
				instructions.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.UMinusInt(instructions.b)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				instructions.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.UMinusFloat(instructions.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Addition n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.AddInt(instructions_left.b, instructions_right.b)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.AddFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Subtraction n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.SubInt(instructions_left.b, instructions_right.b)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.SubFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Multiplication n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.MultInt(instructions_left.b, instructions_right.b)));
			} else if (n.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.MultFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.IntegerDivision n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.DivInt(instructions_left.b, instructions_right.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Modulo n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.ModInt(instructions_left.b, instructions_right.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.FloatDivision n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.DivFloat(instructions_left.b, instructions_right.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.GreaterThan n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GtInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GtFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.GreaterOrEqualThan n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GeInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.GeFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.LessThan n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LtInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LtFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.LessOrEqualThan n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LeInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.LeFloat(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Equal n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqFloat(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.BooleanType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.EqBool(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.NotEqual n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			if (n.left.type == Algo.AST.IntegerType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqInt(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.FloatType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqFloat(instructions_left.b, instructions_right.b)));
			} else if (n.left.type == Algo.AST.BooleanType.get()) {
				instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.NeqBool(instructions_left.b, instructions_right.b)));
			}

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.And n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.And(instructions_left.b, instructions_right.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Or n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_left = visit(n.left);
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions_right = visit(n.right);

			instructions_left.a.addAll(instructions_right.a);
			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions_left.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.Or(instructions_left.b, instructions_right.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions_left.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.Not n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = visit(n.opd);

			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.Not(instructions.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.IntegerCast n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = visit(n.opd);

			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.IntegerCast(instructions.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions.a, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> visit(Algo.AST.FloatCast n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument> instructions = visit(n.opd);

			SAlgo.AST.TempVar temp = tempVarBuilder.next();
			instructions.a.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.FloatCast(instructions.b)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.Argument>(instructions.a, temp);
		}
	}
}
