package Translate;

import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.misc.Pair;

import SAlgo.AST.Instruction;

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
			
			List<Instruction> instructions = translateCode(n.code, n.tempVarBuilder);
			return new SAlgo.AST.Function(n.id, instructions);
		}
	}

	private static List<SAlgo.AST.Instruction> translateCode(Algo.AST.Code n, SAlgo.AST.TempVar.Builder tempVarBuilder) throws AlgoError.LocationError {
		List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

		for (Algo.AST.StatementNode statement : n.statements) {
			instructions.addAll(TranslateStatement.translate(statement, tempVarBuilder));
		}

		return instructions;
	}

	private static class TranslateStatement extends Algo.Visitor<List<SAlgo.AST.Instruction>> {

		private SAlgo.AST.TempVar.Builder tempVarBuilder;

		private TranslateStatement(SAlgo.AST.TempVar.Builder tempVarBuilder) {
			this.tempVarBuilder = tempVarBuilder;
		}

		private static List<SAlgo.AST.Instruction> translate(Algo.AST.StatementNode n, SAlgo.AST.TempVar.Builder tempVarBuilder) throws AlgoError.LocationError {
			TranslateStatement translator = new TranslateStatement(tempVarBuilder);

			return translator.visit(n);
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableAssignation n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> instructions = TranslateExpression.translate(n.value, tempVarBuilder);

			instructions.a.add(new SAlgo.AST.Assignation(n.variable.declaration.temp, instructions.b));

			return instructions.a;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.ExpressionStatement n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> instructions = TranslateExpression.translate(n.expression, tempVarBuilder);

			return instructions.a;
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.VariableDeclaration n) throws AlgoError.LocationError {
			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.IfThenElse n) throws AlgoError.LocationError {
			// TODO

			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.While n) throws AlgoError.LocationError {
			// TODO

			return new ArrayList<SAlgo.AST.Instruction>();
		}

		@Override
		protected List<SAlgo.AST.Instruction> visit(Algo.AST.Return n) throws AlgoError.LocationError {
			Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> instructions = TranslateExpression.translate(n.value, tempVarBuilder);

			instructions.a.add(new SAlgo.AST.Return(instructions.b));

			return instructions.a;
		}
	}

	private static class TranslateExpression extends Algo.Visitor<Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar>> {

		private SAlgo.AST.TempVar.Builder tempVarBuilder;

		private TranslateExpression(SAlgo.AST.TempVar.Builder tempVarBuilder) {
			this.tempVarBuilder = tempVarBuilder;
		}

		private static Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> translate(Algo.AST.ExpressionNode n, SAlgo.AST.TempVar.Builder tempVarBuilder) throws AlgoError.LocationError {
			TranslateExpression translator = new TranslateExpression(tempVarBuilder);

			return translator.visit(n);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> visit(Algo.AST.IntegerLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			SAlgo.AST.TempVar temp = tempVarBuilder.next();

			instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.IntegerLiteral(n.value)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar>(instructions, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> visit(Algo.AST.BooleanLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			SAlgo.AST.TempVar temp = tempVarBuilder.next();

			instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.BooleanLiteral(n.value)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar>(instructions, temp);
		}

		@Override
		protected Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar> visit(Algo.AST.FloatLiteral n) throws AlgoError.LocationError {
			List<SAlgo.AST.Instruction> instructions = new ArrayList<SAlgo.AST.Instruction>();

			SAlgo.AST.TempVar temp = tempVarBuilder.next();

			instructions.add(new SAlgo.AST.Assignation(temp, new SAlgo.AST.FloatLiteral(n.value)));

			return new Pair<List<SAlgo.AST.Instruction>, SAlgo.AST.TempVar>(instructions, temp);
		}
	}
}
