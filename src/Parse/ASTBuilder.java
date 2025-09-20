package Parse;

import java.util.List;

import java.util.ArrayList;

import AST.*;

public class ASTBuilder extends AlgoBaseVisitor<AST.Node> {

	@Override
	public AST.Node visitAlgo(AlgoParser.AlgoContext ctx) {
		AST.Node lexicon = visit(ctx.lexicon());
		AST.Node function = visit(ctx.function());

		return new AST.Algo(lexicon, function);
	}

	@Override
	public AST.Node visitLexicon(AlgoParser.LexiconContext ctx) {
		List<AST.VariableDeclaration> declarations = new ArrayList<AST.VariableDeclaration>();
		for (AlgoParser.DeclarationContext declaration : ctx.declaration()) {
			String id = declaration.ID().getText();
			AST.Node type = visit(declaration.type());
			declarations.add(new AST.VariableDeclaration(id, type));
		}

		return new AST.VariableDeclarationList(declarations);
	}

	@Override
	public AST.Node visitTypeInteger(AlgoParser.TypeIntegerContext ctx) {
		return AST.IntegerType.get();
	}

	@Override
	public AST.Node visitTypeBoolean(AlgoParser.TypeBooleanContext ctx) {
		return AST.BooleanType.get();
	}

	@Override
	public AST.Node visitTypeString(AlgoParser.TypeStringContext ctx) {
		return AST.StringType.get();
	}

	@Override
	public AST.Node visitFunction(AlgoParser.FunctionContext ctx) {
		String name = ctx.ID().getText();

		List<AST.VariableDeclaration> declarations = new ArrayList<AST.VariableDeclaration>();
		for (AlgoParser.DeclarationContext declaration : ctx.argListDef().declaration()) {
			String id = declaration.ID().getText();
			AST.Node type = visit(declaration.type());
			declarations.add(new AST.VariableDeclaration(id, type));
		}

		AST.Node return_type;
		if (ctx.type() != null) {
			return_type = visit(ctx.type());
		} else {
			return_type = AST.VoidType.get();
		}

		AST.Node code = visit(ctx.code());

		return new AST.FunctionDeclaration(name, new AST.VariableDeclarationList(declarations), return_type, code);
	}

	@Override
	public AST.Node visitCode(AlgoParser.CodeContext ctx) {
		List<AST.Node> code = new ArrayList<AST.Node>();
		for (AlgoParser.StatementContext statement : ctx.statement()) {
			code.add(visit(statement));
		}

		return new AST.Code(code);
	}

	@Override
	public AST.Node visitStatAssign(AlgoParser.StatAssignContext ctx) {
		return visit(ctx.assign());
	}

	@Override
	public AST.Node visitStatDeclaration(AlgoParser.StatDeclarationContext ctx) {
		String id = ctx.declaration().ID().getText();
		AST.Node type = visit(ctx.declaration().type());
		return new AST.VariableDeclaration(id, type);
	}

	@Override
	public AST.Node visitStatExpression(AlgoParser.StatExpressionContext ctx) {
		return visit(ctx.expression());
	}

	@Override
	public AST.Node visitStatIf(AlgoParser.StatIfContext ctx) {
		return visit(ctx.if_());
	}

	@Override
	public AST.Node visitStatWhile(AlgoParser.StatWhileContext ctx) {
		return visit(ctx.while_());
	}

	@Override
	public AST.Node visitStatFor(AlgoParser.StatForContext ctx) {
		return visit(ctx.for_());
	}

	@Override
	public AST.Node visitStatReturn(AlgoParser.StatReturnContext ctx) {
		return visit(ctx.return_());
	}

	@Override
	public AST.Node visitAssign(AlgoParser.AssignContext ctx) {
		AST.Node lvalue = new AST.Variable(ctx.ID().getText());
		AST.Node expr = visit(ctx.expression());

		return new AST.Assign(lvalue, expr);
	}

	@Override
	public AST.Node visitIf(AlgoParser.IfContext ctx) {
		AST.Node cond = visit(ctx.expression());
		AST.Node if_code = visit(ctx.code(0));
		AST.Node else_code;

		if (ctx.code(1) != null) {
			else_code = visit(ctx.code(1));
		} else {
			else_code = new AST.Code(new ArrayList<AST.Node>());
		}

		return new AST.IfThenElse(cond, if_code, else_code);
	}

	@Override
	public AST.Node visitWhile(AlgoParser.WhileContext ctx) {
		AST.Node cond = visit(ctx.expression());
		AST.Node code = visit(ctx.code());

		return new AST.While(cond, code);
	}

	@Override
	public AST.Node visitFor(AlgoParser.ForContext ctx) {
		String id = ctx.ID().getText();
		AST.VariableDeclaration declaration = new AST.VariableDeclaration(id, AST.IntegerType.get());
		AST.Node first = visit(ctx.expression(0));
		AST.Node last = visit(ctx.expression(1));
		AST.Node code = visit(ctx.code());

		return new AST.For(declaration, first, last, code);
	}

	@Override
	public AST.Node visitReturn(AlgoParser.ReturnContext ctx) {
		AST.Node expr = visit(ctx.expression());

		return new AST.Return(expr);
	}

	@Override
	public AST.Node visitExprParen(AlgoParser.ExprParenContext ctx) {
		return visit(ctx.expression());
	}

	@Override
	public AST.Node visitExprID(AlgoParser.ExprIDContext ctx) {
		return new AST.Variable(ctx.ID().getText());
	}

	@Override
	public AST.Node visitExprBoolLiteral(AlgoParser.ExprBoolLiteralContext ctx) {
		if ("vrai".equals(ctx.bool.getText())) {
			return new AST.BooleanLiteral(true);
		} else {
			return new AST.BooleanLiteral(false);
		}
	}

	@Override
	public AST.Node visitExprIntLiteral(AlgoParser.ExprIntLiteralContext ctx) {
		return new AST.IntegerLiteral(Integer.valueOf(ctx.NOMBRE().getText()));
	}

	@Override
	public AST.Node visitExprStrLiteral(AlgoParser.ExprStrLiteralContext ctx) {
		String str = ctx.CHAÎNE_LIT().getText();

		return new AST.StringLiteral(str.substring(1, str.length() - 1));
	}

	@Override
	public AST.Node visitExprFunCall(AlgoParser.ExprFunCallContext ctx) {
		return visit(ctx.funCall());
	}

	@Override
	public AST.Node visitExprSign(AlgoParser.ExprSignContext ctx) {
		AST.Node expr = visit(ctx.expression());
		String sign = ctx.sign.getText();

		if (sign == "+") {
			return new AST.UPlus(expr);
		} else {
			return new AST.UMinus(expr);
		}
	}

	@Override
	public AST.Node visitExprMultBinOp(AlgoParser.ExprMultBinOpContext ctx) {
		AST.Node left = visit(ctx.expression(0));
		AST.Node right = visit(ctx.expression(1));
		String op = ctx.op.getText();

		if ("*".equals(op)) {
			return new AST.Mult(left, right);
		} else {
			return new AST.Div(left, right);
		}
	}

	@Override
	public AST.Node visitExprAddBinOp(AlgoParser.ExprAddBinOpContext ctx) {
		AST.Node left = visit(ctx.expression(0));
		AST.Node right = visit(ctx.expression(1));
		String op = ctx.op.getText();

		if ("+".equals(op)) {
			return new AST.Add(left, right);
		} else {
			return new AST.Sub(left, right);
		}
	}

	@Override
	public AST.Node visitExprComp(AlgoParser.ExprCompContext ctx) {
		AST.Node left = visit(ctx.expression(0));
		AST.Node right = visit(ctx.expression(1));
		String op = ctx.op.getText();

		if ("=".equals(op)) {
			return new AST.Equal(left, right);
		} else if ("!=".equals(op) || "≠".equals(op)) {
			return new AST.NotEqual(left, right);
		} else if ("<".equals(op)) {
			return new AST.Inf(left, right);
		} else if ("<=".equals(op) || "≤".equals(op)) {
			return new AST.InfEq(left, right);
		} else if (">".equals(op)) {
			return new AST.Sup(left, right);
		} else {
			return new AST.SupEq(left, right);
		}
	}

	@Override
	public AST.Node visitExprLogicalNot(AlgoParser.ExprLogicalNotContext ctx) {
		AST.Node opd = visit(ctx.expression());

		return new AST.Not(opd);
	}

	@Override
	public AST.Node visitExprLogicalAnd(AlgoParser.ExprLogicalAndContext ctx) {
		AST.Node left = visit(ctx.expression(0));
		AST.Node right = visit(ctx.expression(1));

		return new AST.And(left, right);
	}

	@Override
	public AST.Node visitExprLogicalOr(AlgoParser.ExprLogicalOrContext ctx) {
		AST.Node left = visit(ctx.expression(0));
		AST.Node right = visit(ctx.expression(1));

		return new AST.Or(left, right);
	}

	@Override
	public AST.Node visitFunCall(AlgoParser.FunCallContext ctx) {
		String id = ctx.ID().getText();

		List<AST.Node> args = new ArrayList<AST.Node>();
		for (AlgoParser.ExpressionContext expr : ctx.argList().expression()) {
			args.add(visit(expr));
		}
		
		return new AST.FunctionCall(id, args);
	}
}
