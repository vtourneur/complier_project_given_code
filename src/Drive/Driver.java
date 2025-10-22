package Drive;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Driver {

	public static void drive(String[] args) throws Exception {
		try {
			String input_file = null;
			String output_file = null;
			boolean print_cst = false;
			boolean print_ast = false;
			boolean print_bound_ast = false;
			boolean print_typed_ast = false;

			for (int i = 0 ; i < args.length ; i++) {
				String arg = args[i];

				if (arg.equals("-o")) {
					i++;
					if (i < args.length) {
						arg = args[i];
						if (output_file == null) {
							output_file = arg;
						} else {
							throw new Errors.OptionUsedTwice("-o");
						}
					}
					else {
						throw new Errors.OptionMissingArgument("-o");
					}
				} else if (arg.equals("-cst")) {
					print_cst = true;
				} else if (arg.startsWith("-ast")) {
					print_ast = true;
				} else if (arg.startsWith("-bast")) {
					print_bound_ast = true;
				} else if (arg.startsWith("-tast")) {
					print_typed_ast = true;
				} else if (arg.startsWith("-")) {
					throw new Errors.InvalidOption(arg);
				} else {
					if (input_file == null) {
						input_file = arg;
					} else {
						throw new Errors.MultipleInputFiles();
					}
				}
			}

			if (input_file == null) {
				throw new Errors.MissingInputFile();
			}

			// Step 1
			Parse.AlgoLexer lexer;
			try {
				lexer = new Parse.AlgoLexer(CharStreams.fromFileName(input_file));
			} catch (IOException e) {
				throw new Errors.CantOpenFile(input_file);
			}
			lexer.removeErrorListeners();
			lexer.addErrorListener(new Parse.Errors.ErrorListener());

			CommonTokenStream tokens = new CommonTokenStream(lexer);
			Parse.AlgoParser parser = new Parse.AlgoParser(tokens);
			parser.removeErrorListeners();
			parser.addErrorListener(new Parse.Errors.ErrorListener());

			ParseTree tree = parser.program();

			if (print_cst) {
				System.out.println(tree.toStringTree(parser));
				System.exit(0);
			}

			// Step 2
			Algo.AST.Program ast = Parse.ASTBuilder.build(tree);

			if (print_ast) {
				System.out.print(ast);
				System.exit(0);
			}

			// Step 3
			Bind.Binder.bind(ast);

			if (print_bound_ast) {
				System.out.print(Print.AlgoPrinter.withOptions(true, false).print(ast));
				System.exit(0);
			}

			// Step 4
			Typecheck.Typechecker.typecheck(ast);

			if (print_typed_ast) {
				System.out.print(Print.AlgoPrinter.withOptions(false, true).print(ast));
				System.exit(0);
			}

			// Step 5
			SAlgo.AST.Program ir = Translate.Translator.translate(ast);

			BufferedWriter writer;

			if (output_file == null) {
				writer = new BufferedWriter(new OutputStreamWriter(System.out));
			} else {
				try {
					writer = new BufferedWriter(new FileWriter(output_file));
				} catch (IOException e) {
					throw new Errors.CantOpenFile(output_file);
				}
			} 

			writer.write(ir.toString());

			writer.close();

		} catch (AlgoError.Error e) {
			System.err.println(e);
			System.exit(1);
		}
	}
}
