package Parse;

import java.util.List;
import java.util.ArrayList;

import org.antlr.v4.runtime.tree.ParseTree;

import Algo.AST;
import AlgoError.Location;

public class ASTBuilder {

	public static AST.Program build(ParseTree tree) {
		return BuildProgram.build(tree);
	}

	private static class BuildProgram extends AlgoBaseVisitor<AST.Program> {

		private static AST.Program build(ParseTree tree) {
			BuildProgram builder = new BuildProgram();

			return builder.visit(tree);
		}

		@Override
		public AST.Program visitProgram(AlgoParser.ProgramContext ctx) {
			List<AST.FunctionDefinition> functions = new ArrayList<AST.FunctionDefinition>();
			for (AlgoParser.FunctionContext function : ctx.function()) {
				functions.add(BuildFunctionDeclaration.build(function));
			}

			return new AST.Program(new Location(ctx), functions);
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
			AST.Type type = BuildType.build(ctx.type());
			return new AST.VariableDeclaration(new Location(ctx), id, type);
		}
	}

	private static class BuildType extends AlgoBaseVisitor<AST.Type> {

		private static AST.Type build(ParseTree tree) {
			BuildType builder = new BuildType();

			return builder.visit(tree);
		}

		@Override
		public AST.Type visitTypeBoolean(AlgoParser.TypeBooleanContext ctx) {
			return AST.BooleanType.get();
		}

		@Override
		public AST.Type visitTypeInteger(AlgoParser.TypeIntegerContext ctx) {
			return AST.IntegerType.get();
		}

		@Override
		public AST.Type visitTypeFloat(AlgoParser.TypeFloatContext ctx) {
			return AST.FloatType.get();
		}
	}

	private static class BuildFunctionDeclaration extends AlgoBaseVisitor<AST.FunctionDefinition> {

		private static AST.FunctionDefinition build(ParseTree tree) {
			BuildFunctionDeclaration builder = new BuildFunctionDeclaration();

			return builder.visit(tree);
		}

		@Override
		public AST.FunctionDefinition visitFunction(AlgoParser.FunctionContext ctx) {
			String name = ctx.ID().getText();

			List<AST.VariableDeclaration> arguments = new ArrayList<AST.VariableDeclaration>();
			for (AlgoParser.DeclarationContext declaration : ctx.declarationList().declaration()) {
				arguments.add(BuildVariableDeclaration.build(declaration));
			}

			AST.Type return_type = BuildType.build(ctx.type());

			AST.StatementList code = BuildCode.build(ctx.statements());

			AST.Return ret = new AST.Return(new Location(ctx.return_()), BuildExpression.build(ctx.return_().expression()));
			code.statements.add(ret);

			return new AST.FunctionDefinition(
				new Location(ctx),
				name,
				arguments,
				return_type,
				code);
		}
	}

	private static class BuildCode extends AlgoBaseVisitor<AST.StatementList> {

		private static AST.StatementList build(ParseTree tree) {
			BuildCode builder = new BuildCode();

			return builder.visit(tree);
		}

		@Override
		public AST.StatementList visitStatements(AlgoParser.StatementsContext ctx) {
			List<AST.Statement> code = new ArrayList<AST.Statement>();
			for (AlgoParser.StatementContext statement : ctx.statement()) {
				code.add(BuildStatement.build(statement));
			}

			return new AST.StatementList(new Location(ctx), code);
		}
	}

	private static class BuildStatement extends AlgoBaseVisitor<AST.Statement> {

		private static AST.Statement build(ParseTree tree) {
			BuildStatement builder = new BuildStatement();

			return builder.visit(tree);
		}

		@Override
		public AST.Statement visitStatAssignation(AlgoParser.StatAssignationContext ctx) {
			return visit(ctx.assign());
		}

		@Override
		public AST.Statement visitStatDeclaration(AlgoParser.StatDeclarationContext ctx) {
			return BuildVariableDeclaration.build(ctx.declaration());
		}

		@Override
		public AST.Statement visitStatExpression(AlgoParser.StatExpressionContext ctx) {
			return new AST.ExpressionStatement(new Location(ctx), BuildExpression.build(ctx.expression()));
		}

		@Override
		public AST.Statement visitStatIf(AlgoParser.StatIfContext ctx) {
			return visit(ctx.if_());
		}

		@Override
		public AST.Statement visitStatWhile(AlgoParser.StatWhileContext ctx) {
			return visit(ctx.while_());
		}

		@Override
		public AST.Statement visitAssign(AlgoParser.AssignContext ctx) {
			AST.Variable variable = new AST.Variable(new Location(ctx.ID()), ctx.ID().getText());
			AST.Expression expr = BuildExpression.build(ctx.expression());

			return new AST.VariableAssignation(new Location(ctx), variable, expr);
		}

		@Override
		public AST.Statement visitIf(AlgoParser.IfContext ctx) {
			AST.Expression cond = BuildExpression.build(ctx.expression());
			AST.StatementList if_code = BuildCode.build(ctx.statements(0));
			AST.StatementList else_code;

			if (ctx.statements(1) != null) {
				else_code = BuildCode.build(ctx.statements(1));
			} else {
				else_code = new AST.StatementList(null, new ArrayList<AST.Statement>());
			}

			return new AST.IfThenElse(new Location(ctx), cond, if_code, else_code);
		}

		@Override
		public AST.Statement visitWhile(AlgoParser.WhileContext ctx) {
			AST.Expression cond = BuildExpression.build(ctx.expression());
			AST.StatementList code = BuildCode.build(ctx.statements());

			return new AST.While(new Location(ctx), cond, code);
		}

		@Override
		public AST.Statement visitReturn(AlgoParser.ReturnContext ctx) {
			AST.Expression expr = BuildExpression.build(ctx.expression());

			return new AST.Return(new Location(ctx), expr);
		}
	}

	private static class BuildExpression extends AlgoBaseVisitor<AST.Expression> {

		private static AST.Expression build(ParseTree tree) {
			BuildExpression builder = new BuildExpression();

			return builder.visit(tree);
		}

		@Override
		public AST.Expression visitExprParen(AlgoParser.ExprParenContext ctx) {
			return visit(ctx.expression());
		}

		@Override
		public AST.Expression visitExprID(AlgoParser.ExprIDContext ctx) {
			return new AST.Variable(new Location(ctx), ctx.ID().getText());
		}

		@Override
		public AST.Expression visitExprBooleanLiteral(AlgoParser.ExprBooleanLiteralContext ctx) {
			if (ctx.bool.getText().equals("vrai")) {
				return new AST.BooleanLiteral(new Location(ctx), true);
			} else {
				return new AST.BooleanLiteral(new Location(ctx), false);
			}
		}

		@Override
		public AST.Expression visitExprIntegerLiteral(AlgoParser.ExprIntegerLiteralContext ctx) {
			return new AST.IntegerLiteral(new Location(ctx), Integer.valueOf(ctx.NOMBRE_ENTIER().getText()));
		}

		@Override
		public AST.Expression visitExprFloatLiteral(AlgoParser.ExprFloatLiteralContext ctx) {
			return new AST.FloatLiteral(new Location(ctx), Float.valueOf(ctx.NOMBRE_RÉEL().getText()));
		}

		@Override
		public AST.Expression visitExprFunctionCall(AlgoParser.ExprFunctionCallContext ctx) {
			return visit(ctx.funCall());
		}

		@Override
		public AST.Expression visitExprSign(AlgoParser.ExprSignContext ctx) {
			AST.Expression expr = visit(ctx.expression());
			String sign = ctx.sign.getText();

			if (sign.equals("+")) {
				return new AST.UnaryPlus(new Location(ctx), expr);
			} else {
				return new AST.UnaryMinus(new Location(ctx), expr);
			}
		}

		@Override
		public AST.Expression visitExprMultBinOp(AlgoParser.ExprMultBinOpContext ctx) {
			AST.Expression left = visit(ctx.expression(0));
			AST.Expression right = visit(ctx.expression(1));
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
		public AST.Expression visitExprAddBinOp(AlgoParser.ExprAddBinOpContext ctx) {
			AST.Expression left = visit(ctx.expression(0));
			AST.Expression right = visit(ctx.expression(1));
			String op = ctx.op.getText();

			if (op.equals("+")) {
				return new AST.Addition(new Location(ctx), left, right);
			} else {
				return new AST.Subtraction(new Location(ctx), left, right);
			}
		}

		@Override
		public AST.Expression visitExprComp(AlgoParser.ExprCompContext ctx) {
			AST.Expression left = visit(ctx.expression(0));
			AST.Expression right = visit(ctx.expression(1));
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
		public AST.Expression visitExprLogicalNot(AlgoParser.ExprLogicalNotContext ctx) {
			AST.Expression opd = visit(ctx.expression());

			return new AST.Not(new Location(ctx), opd);
		}

		@Override
		public AST.Expression visitExprLogicalAnd(AlgoParser.ExprLogicalAndContext ctx) {
			AST.Expression left = visit(ctx.expression(0));
			AST.Expression right = visit(ctx.expression(1));

			return new AST.And(new Location(ctx), left, right);
		}

		@Override
		public AST.Expression visitExprLogicalOr(AlgoParser.ExprLogicalOrContext ctx) {
			AST.Expression left = visit(ctx.expression(0));
			AST.Expression right = visit(ctx.expression(1));

			return new AST.Or(new Location(ctx), left, right);
		}

		@Override
		public AST.Expression visitFunCall(AlgoParser.FunCallContext ctx) {
			String id = ctx.ID().getText();

			List<AST.Expression> args = new ArrayList<AST.Expression>();
			for (AlgoParser.ExpressionContext expr : ctx.expression()) {
				args.add(visit(expr));
			}
			
			return new AST.FunctionCall(new Location(ctx), id, args);
		}
	}
}
