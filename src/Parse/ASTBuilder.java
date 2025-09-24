package Parse;

import java.util.List;
import java.util.ArrayList;

import org.antlr.v4.runtime.tree.ParseTree;

import Algo.AST;
import AlgoError.Location;

public class ASTBuilder {

	public static AST.Algo build(ParseTree tree) {
		return BuildAlgo.build(tree);
	}

	private static class BuildAlgo extends AlgoBaseVisitor<AST.Algo> {

		private static AST.Algo build(ParseTree tree) {
			BuildAlgo builder = new BuildAlgo();

			return builder.visit(tree);
		}

		@Override
		public AST.Algo visitAlgo(AlgoParser.AlgoContext ctx) {
			List<AST.FunctionDeclaration> functions = new ArrayList<AST.FunctionDeclaration>();
			for (AlgoParser.FunctionContext function : ctx.function()) {
				functions.add(BuildFunctionDeclaration.build(function));
			}

			return new AST.Algo(new Location(ctx), functions);
		}
	}

	private static class BuildVariableDeclarationList extends AlgoBaseVisitor<AST.VariableDeclarationList> {

		private static AST.VariableDeclarationList build(ParseTree tree) {
			BuildVariableDeclarationList builder = new BuildVariableDeclarationList();

			return builder.visit(tree);
		}

		@Override
		public AST.VariableDeclarationList visitLexicon(AlgoParser.LexiconContext ctx) {
			List<AST.VariableDeclaration> declarations = new ArrayList<AST.VariableDeclaration>();
			for (AlgoParser.DeclarationContext declaration : ctx.declaration()) {
				declarations.add(BuildVariableDeclaration.build(declaration));
			}

			return new AST.VariableDeclarationList(new Location(ctx), declarations);
		}

		@Override
		public AST.VariableDeclarationList visitDeclarationList(AlgoParser.DeclarationListContext ctx) {
			List<AST.VariableDeclaration> declarations = new ArrayList<AST.VariableDeclaration>();
			for (AlgoParser.DeclarationContext declaration : ctx.declaration()) {
				declarations.add(BuildVariableDeclaration.build(declaration));
			}

			return new AST.VariableDeclarationList(new Location(ctx), declarations);
		}
	}

	private static class BuildVariableDeclaration extends AlgoBaseVisitor<AST.VariableDeclaration> {

		private static AST.VariableDeclaration build(ParseTree tree) {
			BuildVariableDeclaration builder = new BuildVariableDeclaration();

			return builder.visit(tree);
		}

		@Override
		public AST.VariableDeclaration visitDeclaration(AlgoParser.DeclarationContext ctx) {
			String id = ctx.ID().getText();
			AST.TypeNode type = BuildType.build(ctx.type());
			return new AST.VariableDeclaration(new Location(ctx), id, type);
		}
	}

	private static class BuildType extends AlgoBaseVisitor<AST.TypeNode> {

		private static AST.TypeNode build(ParseTree tree) {
			BuildType builder = new BuildType();

			return builder.visit(tree);
		}

		@Override
		public AST.TypeNode visitTypeBoolean(AlgoParser.TypeBooleanContext ctx) {
			return AST.BooleanType.get();
		}

		@Override
		public AST.TypeNode visitTypeInteger(AlgoParser.TypeIntegerContext ctx) {
			return AST.IntegerType.get();
		}

		@Override
		public AST.TypeNode visitTypeFloat(AlgoParser.TypeFloatContext ctx) {
			return AST.FloatType.get();
		}

		@Override
		public AST.TypeNode visitTypeString(AlgoParser.TypeStringContext ctx) {
			return AST.StringType.get();
		}
	}

	private static class BuildFunctionDeclaration extends AlgoBaseVisitor<AST.FunctionDeclaration> {

		private static AST.FunctionDeclaration build(ParseTree tree) {
			BuildFunctionDeclaration builder = new BuildFunctionDeclaration();

			return builder.visit(tree);
		}

		@Override
		public AST.FunctionDeclaration visitFunction(AlgoParser.FunctionContext ctx) {
			String name = ctx.ID().getText();

			AST.VariableDeclarationList lexicon;
			if (ctx.lexicon() != null) {
				lexicon = BuildVariableDeclarationList.build(ctx.lexicon());
			} else {
				lexicon = new AST.VariableDeclarationList(null, new ArrayList<AST.VariableDeclaration>());
			}

			AST.VariableDeclarationList arguments = BuildVariableDeclarationList.build(ctx.declarationList());

			AST.TypeNode return_type;
			if (ctx.type() != null) {
				return_type = BuildType.build(ctx.type());
			} else {
				return_type = AST.VoidType.get();
			}

			AST.Code code = BuildCode.build(ctx.code());

			return new AST.FunctionDeclaration(
				new Location(ctx),
				name,
				lexicon,
				arguments,
				return_type,
				code);
		}
	}

	private static class BuildCode extends AlgoBaseVisitor<AST.Code> {

		private static AST.Code build(ParseTree tree) {
			BuildCode builder = new BuildCode();

			return builder.visit(tree);
		}

		@Override
		public AST.Code visitCode(AlgoParser.CodeContext ctx) {
			List<AST.StatementNode> code = new ArrayList<AST.StatementNode>();
			for (AlgoParser.StatementContext statement : ctx.statement()) {
				code.add(BuildStatement.build(statement));
			}

			return new AST.Code(new Location(ctx), code);
		}
	}

	private static class BuildStatement extends AlgoBaseVisitor<AST.StatementNode> {

		private static AST.StatementNode build(ParseTree tree) {
			BuildStatement builder = new BuildStatement();

			return builder.visit(tree);
		}

		@Override
		public AST.StatementNode visitStatAssignation(AlgoParser.StatAssignationContext ctx) {
			return visit(ctx.assign());
		}

		@Override
		public AST.StatementNode visitStatDeclaration(AlgoParser.StatDeclarationContext ctx) {
			return BuildVariableDeclaration.build(ctx.declaration());
		}

		@Override
		public AST.StatementNode visitStatExpression(AlgoParser.StatExpressionContext ctx) {
			return new AST.ExpressionStatement(new Location(ctx), BuildExpression.build(ctx.expression()));
		}

		@Override
		public AST.StatementNode visitStatIf(AlgoParser.StatIfContext ctx) {
			return visit(ctx.if_());
		}

		@Override
		public AST.StatementNode visitStatWhile(AlgoParser.StatWhileContext ctx) {
			return visit(ctx.while_());
		}

		@Override
		public AST.StatementNode visitStatFor(AlgoParser.StatForContext ctx) {
			return visit(ctx.for_());
		}

		@Override
		public AST.StatementNode visitStatReturn(AlgoParser.StatReturnContext ctx) {
			return visit(ctx.return_());
		}

		@Override
		public AST.StatementNode visitAssign(AlgoParser.AssignContext ctx) {
			AST.Variable variable = new AST.Variable(new Location(ctx), ctx.ID().getText());
			AST.ExpressionNode expr = BuildExpression.build(ctx.expression());

			return new AST.VariableAssignation(new Location(ctx), variable, expr);
		}

		@Override
		public AST.StatementNode visitIf(AlgoParser.IfContext ctx) {
			AST.ExpressionNode cond = BuildExpression.build(ctx.expression());
			AST.Code if_code = BuildCode.build(ctx.code(0));
			AST.Code else_code;

			if (ctx.code(1) != null) {
				else_code = BuildCode.build(ctx.code(1));
			} else {
				else_code = new AST.Code(null, new ArrayList<AST.StatementNode>());
			}

			return new AST.IfThenElse(new Location(ctx), cond, if_code, else_code);
		}

		@Override
		public AST.StatementNode visitWhile(AlgoParser.WhileContext ctx) {
			AST.ExpressionNode cond = BuildExpression.build(ctx.expression());
			AST.Code code = BuildCode.build(ctx.code());

			return new AST.While(new Location(ctx), cond, code);
		}

		@Override
		public AST.StatementNode visitFor(AlgoParser.ForContext ctx) {
			String id = ctx.ID().getText();
			AST.VariableDeclaration declaration = new AST.VariableDeclaration(new Location(ctx), id, AST.IntegerType.get());
			AST.ExpressionNode first = BuildExpression.build(ctx.expression(0));
			AST.ExpressionNode last = BuildExpression.build(ctx.expression(1));
			AST.Code code = BuildCode.build(ctx.code());

			return new AST.For(new Location(ctx), declaration, first, last, code);
		}

		@Override
		public AST.StatementNode visitReturn(AlgoParser.ReturnContext ctx) {
			AST.ExpressionNode expr = BuildExpression.build(ctx.expression());

			return new AST.Return(new Location(ctx), expr);
		}
	}

	private static class BuildExpression extends AlgoBaseVisitor<AST.ExpressionNode> {

		private static AST.ExpressionNode build(ParseTree tree) {
			BuildExpression builder = new BuildExpression();

			return builder.visit(tree);
		}

		@Override
		public AST.ExpressionNode visitExprParen(AlgoParser.ExprParenContext ctx) {
			return visit(ctx.expression());
		}

		@Override
		public AST.ExpressionNode visitExprID(AlgoParser.ExprIDContext ctx) {
			return new AST.Variable(new Location(ctx), ctx.ID().getText());
		}

		@Override
		public AST.ExpressionNode visitExprBooleanLiteral(AlgoParser.ExprBooleanLiteralContext ctx) {
			if (ctx.bool.getText().equals("vrai")) {
				return new AST.BooleanLiteral(new Location(ctx), true);
			} else {
				return new AST.BooleanLiteral(new Location(ctx), false);
			}
		}

		@Override
		public AST.ExpressionNode visitExprIntegerLiteral(AlgoParser.ExprIntegerLiteralContext ctx) {
			return new AST.IntegerLiteral(new Location(ctx), Integer.valueOf(ctx.NOMBRE_ENTIER().getText()));
		}

		@Override
		public AST.ExpressionNode visitExprFloatLiteral(AlgoParser.ExprFloatLiteralContext ctx) {
			return new AST.FloatLiteral(new Location(ctx), Float.valueOf(ctx.NOMBRE_RÉEL().getText()));
		}

		@Override
		public AST.ExpressionNode visitExprStringLiteral(AlgoParser.ExprStringLiteralContext ctx) {
			String str = ctx.CHAÎNE_LIT().getText();

			return new AST.StringLiteral(new Location(ctx), str.substring(1, str.length() - 1));
		}

		@Override
		public AST.ExpressionNode visitExprFunctionCall(AlgoParser.ExprFunctionCallContext ctx) {
			return visit(ctx.funCall());
		}

		@Override
		public AST.ExpressionNode visitExprSign(AlgoParser.ExprSignContext ctx) {
			AST.ExpressionNode expr = visit(ctx.expression());
			String sign = ctx.sign.getText();

			if (sign.equals("+")) {
				return new AST.UnaryPlus(new Location(ctx), expr);
			} else {
				return new AST.UnaryMinus(new Location(ctx), expr);
			}
		}

		@Override
		public AST.ExpressionNode visitExprMultBinOp(AlgoParser.ExprMultBinOpContext ctx) {
			AST.ExpressionNode left = visit(ctx.expression(0));
			AST.ExpressionNode right = visit(ctx.expression(1));
			String op = ctx.op.getText();

			if (op.equals("*")) {
				return new AST.Multiplication(new Location(ctx), left, right);
			} else if (op.equals("÷")) {
				return new AST.IntegerDivision(new Location(ctx), left, right);
			} else if (op.equals("mod")) {
				return new AST.Modulo(new Location(ctx), left, right);
			} else {
				return new AST.FloatDivision(new Location(ctx), left, right);
			}
		}

		@Override
		public AST.ExpressionNode visitExprAddBinOp(AlgoParser.ExprAddBinOpContext ctx) {
			AST.ExpressionNode left = visit(ctx.expression(0));
			AST.ExpressionNode right = visit(ctx.expression(1));
			String op = ctx.op.getText();

			if (op.equals("+")) {
				return new AST.Addition(new Location(ctx), left, right);
			} else {
				return new AST.Subtraction(new Location(ctx), left, right);
			}
		}

		@Override
		public AST.ExpressionNode visitExprComp(AlgoParser.ExprCompContext ctx) {
			AST.ExpressionNode left = visit(ctx.expression(0));
			AST.ExpressionNode right = visit(ctx.expression(1));
			String op = ctx.op.getText();

			if (op.equals("=")) {
				return new AST.Equal(new Location(ctx), left, right);
			} else if (op.equals("!=") || op.equals("≠")) {
				return new AST.NotEqual(new Location(ctx), left, right);
			} else if (op.equals("<")) {
				return new AST.LessThan(new Location(ctx), left, right);
			} else if (op.equals("<=") || op.equals("≤")) {
				return new AST.LessOrEqualThan(new Location(ctx), left, right);
			} else if (op.equals(">")) {
				return new AST.GreaterThan(new Location(ctx), left, right);
			} else {
				return new AST.GreaterOrEqualThan(new Location(ctx), left, right);
			}
		}

		@Override
		public AST.ExpressionNode visitExprLogicalNot(AlgoParser.ExprLogicalNotContext ctx) {
			AST.ExpressionNode opd = visit(ctx.expression());

			return new AST.Not(new Location(ctx), opd);
		}

		@Override
		public AST.ExpressionNode visitExprLogicalAnd(AlgoParser.ExprLogicalAndContext ctx) {
			AST.ExpressionNode left = visit(ctx.expression(0));
			AST.ExpressionNode right = visit(ctx.expression(1));

			return new AST.And(new Location(ctx), left, right);
		}

		@Override
		public AST.ExpressionNode visitExprLogicalOr(AlgoParser.ExprLogicalOrContext ctx) {
			AST.ExpressionNode left = visit(ctx.expression(0));
			AST.ExpressionNode right = visit(ctx.expression(1));

			return new AST.Or(new Location(ctx), left, right);
		}

		@Override
		public AST.ExpressionNode visitFunCall(AlgoParser.FunCallContext ctx) {
			String id = ctx.ID().getText();

			List<AST.ExpressionNode> args = new ArrayList<AST.ExpressionNode>();
			for (AlgoParser.ExpressionContext expr : ctx.expression()) {
				args.add(visit(expr));
			}
			
			return new AST.FunctionCall(new Location(ctx), id, args);
		}
	}
}
