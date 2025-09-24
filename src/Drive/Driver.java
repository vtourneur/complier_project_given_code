package Drive;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import Algo.AST;

public class Driver {

	public static void drive(String[] args) throws Exception {
		try {
			String input_file = null;
			String output_file = null;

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

			Parse.AlgoLexer lexer;
			try {
				lexer = new Parse.AlgoLexer(CharStreams.fromFileName(input_file));
			} catch (IOException e) {
				throw new Errors.CantOpenFile(input_file);
			}
			CommonTokenStream tokens = new CommonTokenStream(lexer);
			Parse.AlgoParser parser = new Parse.AlgoParser(tokens);

			ParseTree tree = parser.algo();

			AST.Algo ast = Parse.ASTBuilder.build(tree);

			Bind.Binder.bind(ast);

			Typecheck.Typechecker.typecheck(ast);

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

			Print.AlgoPrinter printer = new Print.AlgoPrinter();

			writer.write(printer.print(ast));

			writer.close();

		} catch (AlgoError.Error e) {
			System.err.println(e);
			System.exit(1);
		}
	}
}
