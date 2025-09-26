package SAlgo;

public abstract class Visitor<T> {

	protected T visit(AST.Node n) {
		return n.accept(this);
	}

	protected T visit(AST.Program n) {
		for (AST.Function function : n.functions) {
			visit(function);
		}

		return null;
	}

	protected T visit(AST.Function n) {
		for (AST.Instruction instruction : n.instructions) {
			visit(instruction);
		}

		return null;
	}

	protected T visit(AST.Assignation n) {
		visit(n.destination);
		visit(n.expression);

		return null;
	}

	protected T visit(AST.Label n) {
		return null;
	}

	protected T visit(AST.LabelDefinition n) {
		visit(n.label);

		return null;
	}

	protected T visit(AST.Jump n) {
		visit(n.destination);

		return null;
	}

	protected T visit(AST.ConditionalJump n) {
		visit(n.condition);
		visit(n.destinationTrue);
		visit(n.destinationFalse);

		return null;
	}

	protected T visit(AST.Return n) {
		visit(n.value);

		return null;
	}

	protected T visit(AST.AddInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.MultInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.SubInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.DivInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.ModInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.AddFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.SubFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.MultFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.DivFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LeInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LtInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GeInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GtInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.EqInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NeqInt n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LeFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.LtFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GeFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.GtFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.EqFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NeqFloat n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.EqBool n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.NeqBool n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.Or n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.And n) {
		visit(n.left);
		visit(n.right);

		return null;
	}

	protected T visit(AST.UMinusInt n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.UMinusFloat n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.Not n) {
		visit(n.opd);

		return null;
	}

	protected T visit(AST.FunctionCall n) {
		for (AST.Argument argument : n.arguments) {
			visit(argument);
		}

		return null;
	}

	protected T visit(AST.TempVar n) {
		return null;
	}

	protected T visit(AST.IntegerLiteral n) {
		return null;
	}

	protected T visit(AST.FloatLiteral n) {
		return null;
	}

	protected T visit(AST.BooleanLiteral n) {
		return null;
	}
}
