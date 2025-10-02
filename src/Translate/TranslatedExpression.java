package Translate;

import java.util.List;

import SAlgo.AST.Argument;
import SAlgo.AST.Instruction;

public class TranslatedExpression {

	List<SAlgo.AST.Instruction> instructions;
	SAlgo.AST.Argument result;
	boolean reusable;

	public TranslatedExpression(List<Instruction> instructions, Argument result, boolean reusable) {
		this.instructions = instructions;
		this.result = result;
		this.reusable = reusable;
	}

	public TranslatedExpression(List<Instruction> instructions, Argument result) {
		this.instructions = instructions;
		this.result = result;
		this.reusable = false;
	}
}


