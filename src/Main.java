import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
	public static void main(String[] args) throws Exception {
		try {
			Parse.AlgoLexer lexer = new Parse.AlgoLexer(CharStreams.fromFileName("tests/base.algo"));
			CommonTokenStream tokens = new CommonTokenStream(lexer);
			Parse.AlgoParser parser = new Parse.AlgoParser(tokens);

			ParseTree tree = parser.algo();
			AST.AST.Node ast = Parse.ASTBuilder.build(tree);
			Bind.Binder.bind(ast);
			Typecheck.Typechecker.typecheck(ast);

			System.out.print(Print.JavaPrinter.print(ast));

		} catch (AlgoError.Error e) {
			System.out.println(e);
		}
	}
}
