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
				// TODO
			}

			return new AST.Program(new Location(ctx), functions);
		}
	}

	// TODO
}
