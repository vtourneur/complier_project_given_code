package Algo;

import java.util.List;

import AlgoError.Location;

public abstract class AST {

	public static abstract class Node {
		public Location location;

		public Node(Location location) {
			this.location = location;
		}

		public String toString() {
			Print.AlgoPrinter printer = new Print.AlgoPrinter();

			try {
				return printer.print(this);
			} catch (Exception e) {
				return "";
			}
		}

		public abstract <T> T accept(Visitor<T> v) throws AlgoError.LocationError;
	}

	public static class Program extends Node {
		public List<FunctionDefinition> functions;

		public Program(Location location, List<FunctionDefinition> functions) {
			super(location);

			this.functions = functions;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FunctionDefinition extends Node {
		public String id;
		public List<VariableDeclaration> arguments;
		public Type return_type;
		public StatementList code;
		public SAlgo.AST.TempVar.Builder tempVarBuilder;
		public SAlgo.AST.Label.Builder labelBuilder;

		public FunctionDefinition(Location location, String id, List<VariableDeclaration> arguments, Type return_type, StatementList code) {
			super(location);

			this.id = id;
			this.arguments = arguments;
			this.return_type = return_type;
			this.code = code;
			this.tempVarBuilder = new SAlgo.AST.TempVar.Builder();
			this.labelBuilder = new SAlgo.AST.Label.Builder();
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class Type extends Node {
		public Type(Location location) {
			super(location);
		}
	}

	public static class BooleanType extends Type {
		private static final BooleanType instance = new BooleanType();

		private BooleanType() {
			super(null);
		}

		public static BooleanType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IntegerType extends Type {
		private static final IntegerType instance = new IntegerType();

		private IntegerType() {
			super(null);
		}

		public static IntegerType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FloatType extends Type {
		private static final FloatType instance = new FloatType();

		private FloatType() {
			super(null);
		}

		public static FloatType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class StatementList extends Node {
		public List<Statement> statements;

		public StatementList(Location location, List<Statement> statements) {
			super(location);

			this.statements = statements;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class Statement extends Node {
		public Statement(Location location) {
			super(location);
		}
	}

	public static class ExpressionStatement extends Statement {
		public Expression expression;

		public ExpressionStatement(Location location, Expression expression) {
			super(location);

			this.expression = expression;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class VariableDeclaration extends Statement {
		public String id;
		public Type type;
		public SAlgo.AST.TempVar temp;

		public VariableDeclaration(Location location, String id, Type type) {
			super(location);

			this.id = id;
			this.type = type;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IfThenElse extends Statement {
		public Expression cond;
		public StatementList if_code;
		public StatementList else_code;

		public IfThenElse(Location location, Expression cond, StatementList if_code, StatementList else_code) {
			super(location);

			this.cond = cond;
			this.if_code = if_code;
			this.else_code = else_code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class While extends Statement {
		public Expression cond;
		public StatementList code;

		public While(Location location, Expression cond, StatementList code) {
			super(location);

			this.cond = cond;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class VariableAssignation extends Statement {
		public Variable variable;
		public Expression value;

		public VariableAssignation(Location location, Variable variable, Expression value) {
			super(location);

			this.variable = variable;
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Return extends Statement {
		public Expression value;
		public FunctionDefinition function;

		public Return(Location location, Expression value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class Expression extends Node {
		public Expression(Location location) {
			super(location);
		}

		public Type type;
	}

	public static class UnaryPlus extends Expression {
		public Expression opd;

		public UnaryPlus(Location location, Expression opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class UnaryMinus extends Expression {
		public Expression opd;

		public UnaryMinus(Location location, Expression opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Addition extends Expression {
		public Expression left;
		public Expression right;

		public Addition(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Subtraction extends Expression {
		public Expression left;
		public Expression right;

		public Subtraction(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	 }

	public static class Multiplication extends Expression {
		public Expression left;
		public Expression right;

		public Multiplication(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IntegerDivision extends Expression {
		public Expression left;
		public Expression right;

		public IntegerDivision(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Modulo extends Expression {
		public Expression left;
		public Expression right;

		public Modulo(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FloatDivision extends Expression {
		public Expression left;
		public Expression right;

		public FloatDivision(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class GreaterThan extends Expression {
		public Expression left;
		public Expression right;

		public GreaterThan(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class GreaterOrEqualThan extends Expression {
		public Expression left;
		public Expression right;

		public GreaterOrEqualThan(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class LessThan extends Expression {
		public Expression left;
		public Expression right;

		public LessThan(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class LessOrEqualThan extends Expression {
		public Expression left;
		public Expression right;

		public LessOrEqualThan(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Equal extends Expression {
		public Expression left;
		public Expression right;

		public Equal(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class NotEqual extends Expression {
		public Expression left;
		public Expression right;

		public NotEqual(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class And extends Expression {
		public Expression left;
		public Expression right;

		public And(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Or extends Expression {
		public Expression left;
		public Expression right;

		public Or(Location location, Expression left, Expression right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Not extends Expression {
		public Expression opd;

		public Not(Location location, Expression opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IntegerCast extends Expression {
		public Expression opd;

		public IntegerCast(Location location, Expression opd) {
			super(location);

			this.opd = opd;
			this.type = IntegerType.get();
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FloatCast extends Expression {
		public Expression opd;

		public FloatCast(Location location, Expression opd) {
			super(location);

			this.opd = opd;
			this.type = FloatType.get();
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Variable extends Expression {
		public String id;
		public VariableDeclaration declaration;

		public Variable(Location location, String id) {
			super(location);

			this.id = id;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FunctionCall extends Expression {
		public String id;
		public List<Expression> arguments;
		public FunctionDefinition declaration;

		public FunctionCall(Location location, String id, List<Expression> arguments) {
			super(location);

			this.id = id;
			this.arguments = arguments;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class BooleanLiteral extends Expression {
		public boolean value;

		public BooleanLiteral(Location location, boolean value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IntegerLiteral extends Expression {
		public int value;

		public IntegerLiteral(Location location, int value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FloatLiteral extends Expression {
		public float value;

		public FloatLiteral(Location location, float value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}
}
