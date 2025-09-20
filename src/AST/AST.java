package AST;

import java.util.List;

public class AST {

	public static abstract class Node {
		public abstract <T> T accept(Visitor<T> v) throws Exception;
	}

	public static class Algo extends Node {
		public Node declarations;
		public Node function;

		public Algo(Node declarations, Node function) {
			this.declarations = declarations;
			this.function = function;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class VariableDeclarationList extends Node {
		public List<VariableDeclaration> declarations;

		public VariableDeclarationList(List<VariableDeclaration> declarations) {
			this.declarations = declarations;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class VariableDeclaration extends Node {
		public String id;
		public Node type;

		public VariableDeclaration(String id, Node type) {
			this.id = id;
			this.type = type;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class FunctionDeclaration extends Node {
		public String id;
		public VariableDeclarationList declarations;
		public Node return_type;
		public Node code;

		public FunctionDeclaration(String id, VariableDeclarationList declarations, Node return_type, Node code) {
			this.id = id;
			this.declarations = declarations;
			this.return_type = return_type;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static abstract class TypeNode extends Node { }

	public static class VoidType extends TypeNode {
		private static final VoidType instance = new VoidType();

		private VoidType() { }

		public static VoidType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class BooleanType extends TypeNode {
		private static final BooleanType instance = new BooleanType();

		private BooleanType() { }

		public static BooleanType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class IntegerType extends TypeNode {
		private static final IntegerType instance = new IntegerType();

		private IntegerType() { }

		public static IntegerType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class StringType extends TypeNode {
		private static final StringType instance = new StringType();

		private StringType() { }

		public static StringType get() {
			return instance;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Code extends Node {
		public List<Node> statements;

		public Code(List<Node> statements) {
			this.statements = statements;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static abstract class StatementNode extends Node { }

	public static class ExpressionStatement extends StatementNode {
		public Node expr;

		public ExpressionStatement(Node expr) {
			this.expr = expr;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class IfThenElse extends StatementNode {
		public Node cond;
		public Node if_code;
		public Node else_code;

		public IfThenElse(Node cond, Node if_code, Node else_code) {
			this.cond = cond;
			this.if_code = if_code;
			this.else_code = else_code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class While extends StatementNode {
		public Node cond;
		public Node code;

		public While(Node cond, Node code) {
			this.cond = cond;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class For extends StatementNode {
		public VariableDeclaration declaration;
		public Node first;
		public Node last;
		public Node code;

		public For(VariableDeclaration declaration, Node first, Node last, Node code) {
			this.declaration = declaration;
			this.first = first;
			this.last = last;
			this.code = code;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Assign extends StatementNode {
		public Node lvalue;
		public Node value;

		public Assign(Node lvalue, Node value) {
			this.lvalue = lvalue;
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Return extends StatementNode {
		public Node value;

		public Return(Node value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static abstract class ExpressionNode extends Node {
		public TypeNode type;
	}

	public static class UPlus extends ExpressionNode {
		public Node opd;

		public UPlus(Node opd) {
			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class UMinus extends ExpressionNode {
		public Node opd;

		public UMinus(Node opd) {
			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Add extends ExpressionNode {
		public Node left;
		public Node right;

		public Add(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Sub extends ExpressionNode {
		public Node left;
		public Node right;

		public Sub(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	 }

	public static class Mult extends ExpressionNode {
		public Node left;
		public Node right;

		public Mult(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Div extends ExpressionNode {
		public Node left;
		public Node right;

		public Div(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Sup extends ExpressionNode {
		public Node left;
		public Node right;

		public Sup(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class SupEq extends ExpressionNode {
		public Node left;
		public Node right;

		public SupEq(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Inf extends ExpressionNode {
		public Node left;
		public Node right;

		public Inf(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class InfEq extends ExpressionNode {
		public Node left;
		public Node right;

		public InfEq(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Equal extends ExpressionNode {
		public Node left;
		public Node right;

		public Equal(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class NotEqual extends ExpressionNode {
		public Node left;
		public Node right;

		public NotEqual(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class And extends ExpressionNode {
		public Node left;
		public Node right;

		public And(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Or extends ExpressionNode {
		public Node left;
		public Node right;

		public Or(Node left, Node right) {
			this.left = left;
			this.right = right;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Not extends ExpressionNode {
		public Node opd;

		public Not(Node opd) {
			this.opd = opd;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Variable extends ExpressionNode {
		public String id;
		public VariableDeclaration declaration;

		public Variable(String id) {
			this.id = id;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class FunctionCall extends ExpressionNode {
		public String id;
		public List<Node> args;
		public FunctionDeclaration declaration;

		public FunctionCall(String id, List<Node> args) {
			this.id = id;
			this.args = args;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class BooleanLiteral extends ExpressionNode {
		public boolean value;

		public BooleanLiteral(boolean value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class IntegerLiteral extends ExpressionNode {
		public Integer value;

		public IntegerLiteral(Integer value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class StringLiteral extends ExpressionNode {
		public String value;

		public StringLiteral(String value) {
			this.value = value;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}
}
