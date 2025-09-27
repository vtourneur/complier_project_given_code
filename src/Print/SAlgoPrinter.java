package Print;

import SAlgo.AST;
import SAlgo.Visitor;

public class SAlgoPrinter extends Visitor<String> {

	private SAlgoPrinter() { }

	public static String print(AST.Node n) {
		SAlgoPrinter printer = new SAlgoPrinter();
		return printer.visit(n);
	}

	@Override
	protected String visit(AST.Program n) {
		String res = "";

		for (AST.Function function : n.functions) {
			res += visit(function) + "\n";
		}

		return res;
	}

	@Override
	protected String visit(AST.Function n) {
		String s1 = "fun " + n.name + "\n";

		String s2 = "";
		for (AST.Instruction instruction : n.instructions) {
			s2 += visit(instruction) + "\n";
		}

		return s1 + s2;
	}

	@Override
	protected String visit(AST.Assignation n) {
		return visit(n.destination) + " <- " + visit(n.expression);
	}

	@Override
	protected String visit(AST.Label n) {
		return "l" + n.number;
	}

	@Override
	protected String visit(AST.LabelDefinition n) {
		return "label " + n.label;
	}

	@Override
	protected String visit(AST.Jump n) {
		return "jump " + visit(n.destination);
	}

	@Override
	protected String visit(AST.ConditionalJump n) {
		return "cjump " + visit(n.condition) + " " + visit(n.destinationTrue) + " " + visit(n.destinationFalse);
	}

	@Override
	protected String visit(AST.Return n) {
		return "ret " + visit(n.value);
	}

	@Override
	protected String visit(AST.AddInt n) {
		return "add_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.MultInt n) {
		return "mult_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.SubInt n) {
		return "sub_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.DivInt n) {
		return "div_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.ModInt n) {
		return "mod_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.AddFloat n) {
		return "add_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.SubFloat n) {
		return "sub_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.MultFloat n) {
		return "mult_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.DivFloat n) {
		return "div_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.LeInt n) {
		return "le_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.LtInt n) {
		return "lt_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.GeInt n) {
		return "ge_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.GtInt n) {
		return "gt_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.EqInt n) {
		return "eq_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.NeqInt n) {
		return "neq_int " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.LeFloat n) {
		return "le_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.LtFloat n) {
		return "lt_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.GeFloat n) {
		return "ge_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.GtFloat n) {
		return "gt_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.EqFloat n) {
		return "eq_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.NeqFloat n) {
		return "neq_float " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.EqBool n) {
		return "eq_bool " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.NeqBool n) {
		return "neq_bool " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.Or n) {
		return "or " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.And n) {
		return "and " + visit(n.left) + " " + visit(n.right);
	}

	@Override
	protected String visit(AST.UMinusInt n) {
		return "uminus_int " + visit(n.opd);
	}

	@Override
	protected String visit(AST.UMinusFloat n) {
		return "uminus_float " + visit(n.opd);
	}

	@Override
	protected String visit(AST.Not n) {
		return "not " + visit(n.opd);
	}

	@Override
	protected String visit(AST.IntegerCast n) {
		return "int " + visit(n.opd);
	}

	@Override
	protected String visit(AST.FloatCast n) {
		return "float " + visit(n.opd);
	}

	@Override
	protected String visit(AST.FunctionCall n) {
		String res = "call " + n.function;

		for (AST.Argument argument : n.arguments) {
			res += " " + visit(argument);
		}

		return res;
	}

	@Override
	protected String visit(AST.TempVar n) {
		return "t" + n.number;
	}

	@Override
	protected String visit(AST.IntegerLiteral n) {
		return Integer.toString(n.value);
	}

	@Override
	protected String visit(AST.FloatLiteral n) {
		return Float.toString(n.value);
	}

	@Override
	protected String visit(AST.BooleanLiteral n) {
		if (n.value) {
			return "true";
		} else {
			return "false";
		}
	}
}
