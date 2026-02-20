package SAlgo;

import java.util.List;

public abstract class AST {

	public static abstract class Node {
		public String toString() {
			return Print.SAlgoPrinter.print(this);
		}

		public abstract <T> T accept(Visitor<T> v); 
	}

	public static class Program extends Node {
		public List<Function> functions;

		public Program(List<Function> functions) {
			this.functions = functions;
		}

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	public static class Function extends Node {
		// TODO

		public Function() { }

		@Override
		public <T> T accept(Visitor<T> v) {
			return v.visit(this);
		}
	}

	// TODO
}
