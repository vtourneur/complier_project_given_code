package Algo;

import java.util.List;

import AlgoError.Location;

public class AST {

	public static abstract class Node {
		public Location location;

		public Node(Location location) {
			this.location = location;
		}

		public String toString() {
			Print.Printer printer = new Print.AlgoPrinter();

			try {
				return printer.print(this);
			} catch (Exception _) {
				return "";
			}
		}

		public abstract <T> T accept(Visitor<T> v) throws AlgoError.LocationError;
	}

	public static class Algo extends Node {
		public List<FunctionDeclaration> functions;

		public Algo(Location location, List<FunctionDeclaration> functions) {
			super(location);

			this.functions = functions;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class VariableDeclarationList extends Node {
		public List<VariableDeclaration> declarations;

		public VariableDeclarationList(Location location, List<VariableDeclaration> declarations) {
			super(location);

			this.declarations = declarations;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FunctionDeclaration extends Node {
		public String id;
		public VariableDeclarationList lexicon;
		public VariableDeclarationList arguments;
		public TypeNode return_type;
		public Code code;
		public SAlgo.AST.TempVarBuilder tempVarBuilder;
		public SAlgo.AST.LabelBuilder labelBuilder;

		public FunctionDeclaration(Location location, String id, VariableDeclarationList lexicon, VariableDeclarationList arguments, TypeNode return_type, Code code) {
			super(location);

			this.id = id;
			this.lexicon = lexicon;
			this.arguments = arguments;
			this.return_type = return_type;
			this.code = code;
			this.tempVarBuilder = new SAlgo.AST.TempVarBuilder();
			this.labelBuilder = new SAlgo.AST.LabelBuilder();
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class TypeNode extends Node {
		public TypeNode(Location location) {
			super(location);
		}
	}

	public static class VoidType extends TypeNode {
		private static final VoidType instance = new VoidType();

		private VoidType() {
			super(null);
		}

		public static VoidType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class BooleanType extends TypeNode {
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

	public static class IntegerType extends TypeNode {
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

	public static class FloatType extends TypeNode {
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

	public static class StringType extends TypeNode {
		private static final StringType instance = new StringType();

		private StringType() {
			super(null);
		}

		public static StringType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Code extends Node {
		public List<StatementNode> statements;

		public Code(Location location, List<StatementNode> statements) {
			super(location);

			this.statements = statements;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class StatementNode extends Node {
		public StatementNode(Location location) {
			super(location);
		}
	}

	public static class ExpressionStatement extends StatementNode {
		public ExpressionNode expression;

		public ExpressionStatement(Location location, ExpressionNode expression) {
			super(location);

			this.expression = expression;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class VariableDeclaration extends StatementNode {
		public String id;
		public TypeNode type;
		public SAlgo.AST.TempVar temp;

		public VariableDeclaration(Location location, String id, TypeNode type) {
			super(location);

			this.id = id;
			this.type = type;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IfThenElse extends StatementNode {
		public ExpressionNode cond;
		public Code if_code;
		public Code else_code;

		public IfThenElse(Location location, ExpressionNode cond, Code if_code, Code else_code) {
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

	public static class While extends StatementNode {
		public ExpressionNode cond;
		public Code code;

		public While(Location location, ExpressionNode cond, Code code) {
			super(location);

			this.cond = cond;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class For extends StatementNode {
		public VariableDeclaration declaration;
		public ExpressionNode first;
		public ExpressionNode last;
		public Code code;

		public For(Location location, VariableDeclaration declaration, ExpressionNode first, ExpressionNode last, Code code) {
			super(location);

			this.declaration = declaration;
			this.first = first;
			this.last = last;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class VariableAssignation extends StatementNode {
		public Variable variable;
		public ExpressionNode value;

		public VariableAssignation(Location location, Variable variable, ExpressionNode value) {
			super(location);

			this.variable = variable;
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Return extends StatementNode {
		public ExpressionNode value;
		public FunctionDeclaration function;

		public Return(Location location, ExpressionNode value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class JavaCode extends StatementNode {
		public String java_code;

		public JavaCode(Location location, String java_code) {
			super(location);

			this.java_code = java_code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static abstract class ExpressionNode extends Node {
		public ExpressionNode(Location location) {
			super(location);
		}

		public TypeNode type;
	}

	public static class UnaryPlus extends ExpressionNode {
		public ExpressionNode opd;

		public UnaryPlus(Location location, ExpressionNode opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class UnaryMinus extends ExpressionNode {
		public ExpressionNode opd;

		public UnaryMinus(Location location, ExpressionNode opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Addition extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Addition(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Subtraction extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Subtraction(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	 }

	public static class Multiplication extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Multiplication(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class IntegerDivision extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public IntegerDivision(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Modulo extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Modulo(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class FloatDivision extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public FloatDivision(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class GreaterThan extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public GreaterThan(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class GreaterOrEqualThan extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public GreaterOrEqualThan(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class LessThan extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public LessThan(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class LessOrEqualThan extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public LessOrEqualThan(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Equal extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Equal(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class NotEqual extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public NotEqual(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class And extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public And(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Or extends ExpressionNode {
		public ExpressionNode left;
		public ExpressionNode right;

		public Or(Location location, ExpressionNode left, ExpressionNode right) {
			super(location);

			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Not extends ExpressionNode {
		public ExpressionNode opd;

		public Not(Location location, ExpressionNode opd) {
			super(location);

			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class Variable extends ExpressionNode {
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

	public static class FunctionCall extends ExpressionNode {
		public String id;
		public List<ExpressionNode> args;
		public FunctionDeclaration declaration;

		public FunctionCall(Location location, String id, List<ExpressionNode> args) {
			super(location);

			this.id = id;
			this.args = args;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}

	public static class BooleanLiteral extends ExpressionNode {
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

	public static class IntegerLiteral extends ExpressionNode {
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

	public static class FloatLiteral extends ExpressionNode {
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

	public static class StringLiteral extends ExpressionNode {
		public String value;

		public StringLiteral(Location location, String value) {
			super(location);

			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws AlgoError.LocationError {
			return v.visit(this);
		}
	}
}
