package Translate;

import java.util.ArrayList;
import java.util.List;

public abstract class Translator {

	public static SAlgo.AST.Program translate(Algo.AST.Program n) {
		return TranslateAlgo.translate(n);
	}

	private static class TranslateAlgo extends Algo.Visitor<SAlgo.AST.Program> {

		private static SAlgo.AST.Program translate(Algo.AST.Program n) {
			TranslateAlgo translator = new TranslateAlgo();

			return translator.visit(n);
		}

		@Override
		protected SAlgo.AST.Program visit(Algo.AST.Program n) {
			List<SAlgo.AST.Function> functions = new ArrayList<SAlgo.AST.Function>();

			for (Algo.AST.FunctionDefinition function : n.functions) {
				functions.add(TranslateFunction.translate(function));
			}

			return new SAlgo.AST.Program(functions);
		}
	}

	private static class TranslateFunction extends Algo.Visitor<SAlgo.AST.Function> {

		private static SAlgo.AST.Function translate(Algo.AST.FunctionDefinition n) {
			TranslateFunction translator = new TranslateFunction();

			return translator.visit(n);
		}

		@Override
		protected SAlgo.AST.Function visit(Algo.AST.FunctionDefinition n) {
			// TODO
			return new SAlgo.AST.Function();
		}
	}

	// TODO
}
