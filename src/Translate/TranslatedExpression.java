package Translate;

import java.util.List;

import SAlgo.AST.*;

public class TranslatedExpression {
	private List<Instruction> instructions;
	private Argument argument_result;
	private Expression expression_result;

	public TranslatedExpression(List<Instruction> instructions, Argument result) {
		this.instructions = instructions;
		this.argument_result = result;
	}

	public TranslatedExpression(List<Instruction> instructions, Expression result) {
		this.instructions = instructions;
		this.expression_result = result;
	}

	public List<Instruction> store(TempVar temp) {
		if (argument_result != null) {
			instructions.add(new Assignation(temp, argument_result));
		} else {
			instructions.add(new Assignation(temp, expression_result));
		}
		return instructions;
	}

	public static class GetResult {
		public List<Instruction> instructions;
		public Argument argument;

		public GetResult(List<Instruction> instructions, Argument argument) {
			this.instructions = instructions;
			this.argument = argument;
		}
	}

	public GetResult get(TempVar.Builder tempVarBuilder) {
		if (argument_result != null) {
			return new GetResult(instructions, argument_result);
		} else {
			TempVar temp = tempVarBuilder.next();
			instructions.add(new Assignation(temp, expression_result));
			return new GetResult(instructions, temp);
		}
	}
}
