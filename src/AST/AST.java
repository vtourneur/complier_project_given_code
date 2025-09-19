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

	public static class DeclarationList extends Node {
		public List<Node> declarations;

		public DeclarationList(List<Node> declarations) {
			this.declarations = declarations;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Declaration extends Node {
		public String id;
		public Node type;

		public Declaration(String id, Node type) {
			this.id = id;
			this.type = type;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class Function extends Node {
		public String id;
		public Node declarations;
		public Node return_type;
		public Node code;

		public Function(String id, Node declarations, Node return_type, Node code) {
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

	public static class BooleanType extends TypeNode {
		public BooleanType() { }

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class IntegerType extends TypeNode {
		public IntegerType() { }

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class StringType extends TypeNode {
		public StringType() { }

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
		public Declaration declaration;
		public Node first;
		public Node last;
		public Node code;

		public For(Declaration declaration, Node first, Node last, Node code) {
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
		public Declaration declaration;

		public Variable(String id) {
			this.id = id;
		}

		@Override
		public <T> T accept(Visitor<T> v) throws Exception {
			return v.visit(this);
		}
	}

	public static class FunCall extends ExpressionNode {
		public String id;
		public List<Node> args;

		public FunCall(String id, List<Node> args) {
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
