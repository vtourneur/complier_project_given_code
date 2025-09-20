import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Parse.AlgoLexer lexer = new Parse.AlgoLexer(CharStreams.fromFileName("tests/base.algo"));

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        Parse.AlgoParser parser = new Parse.AlgoParser(tokens);

        ParseTree tree = parser.algo();

        Parse.ASTBuilder builder = new Parse.ASTBuilder();

        AST.AST.Node ast = builder.visit(tree);

        System.out.println(Print.Printer.print(ast));

        Bind.Binder.bind(ast);

        Typecheck.Typechecker.typecheck(ast);
    }
}
