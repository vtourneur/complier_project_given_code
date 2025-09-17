import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
    public static void main(String[] args) throws Exception {
        AlgoLexer lexer = new AlgoLexer(CharStreams.fromFileName("tests/example.algo"));

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        AlgoParser parser = new AlgoParser(tokens);

        ParseTree tree = parser.program();

        System.out.println(tree.toStringTree(parser));
    }
}

