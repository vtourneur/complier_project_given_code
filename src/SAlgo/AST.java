package SAlgo;

import java.util.List;

public abstract class AST {

	public static abstract class Node {
		public String toString() {
			return Print.SAlgoPrinter.print(this);
		}

		public abstract <T> T accept(Visitor<T> v); 
	}

	public static class Program extends Node {
		public List<Function> functions;

		public Program(List<Function> functions) {
			this.functions = functions;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Function extends Node {
		public String name;
		public List<Instruction> instructions;

		public Function(String name, List<Instruction> instructions) {
			this.name = name;
			this.instructions = instructions;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static abstract class Instruction extends Node { }

	public static class Assignation extends Instruction {
		public Argument destination;
		public Expression expression;

		public Assignation(Argument destination, Expression expression) {
			this.destination = destination;
			this.expression = expression;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Label extends Node {
		public int number;

		private Label(int number) {
			this.number = number;
		}

		public static class Builder {
			int next;

			public Builder() {
				this.next = 0;
			}

			public Label next() {
				next++;
				return new Label(next - 1);
			}
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class LabelDefinition extends Instruction {
		public Label label;

		public LabelDefinition(Label label) {
			this.label = label;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Jump extends Instruction {
		public Label destination;

		public Jump(Label destination) {
			this.destination = destination;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class ConditionalJump extends Instruction {
		public Argument condition;
		public Label destinationTrue;
		public Label destinationFalse;

		public ConditionalJump(Argument condition, Label destinationTrue, Label destinationFalse) {
			this.condition = condition;
			this.destinationTrue = destinationTrue;
			this.destinationFalse = destinationFalse;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Return extends Instruction {
		public Argument value;

		public Return(Argument value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static abstract class Expression extends Node { }

	public static abstract class BinaryOperation extends Expression {
		public Argument left;
		public Argument right;

		public BinaryOperation(Argument left, Argument right) {
			this.left = left;
			this.right = right;
		}
	}

	public static class AddInt extends BinaryOperation {

		public AddInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class MultInt extends BinaryOperation {

		public MultInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class SubInt extends BinaryOperation {

		public SubInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class DivInt extends BinaryOperation {

		public DivInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class ModInt extends BinaryOperation {

		public ModInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class AddFloat extends BinaryOperation {

		public AddFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class MultFloat extends BinaryOperation {

		public MultFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class SubFloat extends BinaryOperation {

		public SubFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class DivFloat extends BinaryOperation {

		public DivFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class LeInt extends BinaryOperation {

		public LeInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class LtInt extends BinaryOperation {

		public LtInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class GeInt extends BinaryOperation {

		public GeInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class GtInt extends BinaryOperation {

		public GtInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class EqInt extends BinaryOperation {

		public EqInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class NeqInt extends BinaryOperation {

		public NeqInt(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class LeFloat extends BinaryOperation {

		public LeFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class LtFloat extends BinaryOperation {

		public LtFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class GeFloat extends BinaryOperation {

		public GeFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class GtFloat extends BinaryOperation {

		public GtFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class EqFloat extends BinaryOperation {

		public EqFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class NeqFloat extends BinaryOperation {

		public NeqFloat(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class EqBool extends BinaryOperation {

		public EqBool(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class NeqBool extends BinaryOperation {

		public NeqBool(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Or extends BinaryOperation {

		public Or(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class And extends BinaryOperation {

		public And(Argument left, Argument right) {
			super(left, right);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static abstract class UnaryOperation extends Expression {
		public Argument opd;

		public UnaryOperation(Argument opd) {
			this.opd = opd;
		}
	}

	public static class UMinusInt extends UnaryOperation {

		public UMinusInt(Argument opd) {
			super(opd);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class UMinusFloat extends UnaryOperation {

		public UMinusFloat(Argument opd) {
			super(opd);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Not extends UnaryOperation {

		public Not(Argument opd) {
			super(opd);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class FloatCast extends UnaryOperation {

		public FloatCast(Argument opd) {
			super(opd);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class IntegerCast extends UnaryOperation {

		public IntegerCast(Argument opd) {
			super(opd);
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class FunctionCall extends Expression {
		public String function;
		public List<Argument> arguments;

		public FunctionCall(String function, List<Argument> arguments) {
			this.function = function;
			this.arguments = arguments;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static abstract class Argument extends Expression { }

	public static class TempVar extends Argument {
		public int number;

		private TempVar(int number) {
			this.number = number;
		}

		public static class Builder {
			int next;

			public Builder() {
				this.next = 0;
			}

			public TempVar next() {
				next++;
				return new TempVar(next - 1);
			}
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class IntegerLiteral extends Argument {
		public int value;

		public IntegerLiteral(int value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class FloatLiteral extends Argument {
		public float value;

		public FloatLiteral(float value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class BooleanLiteral extends Argument {
		public boolean value;

		public BooleanLiteral(boolean value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}
}
