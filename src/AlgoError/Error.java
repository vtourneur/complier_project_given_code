package AlgoError;

import AST.*;

public abstract class Error extends Exception {
	private Location location;

	public Error(Location location) {
		this.location = location;
	}

	protected abstract String message();

	@Override
	public String toString() {
		return location + ": \033[1;91;49merror: \033[0m" + message();
	}
}
