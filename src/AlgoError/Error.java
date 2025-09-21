package AlgoError;

public abstract class Error extends Exception {
	public abstract String getMessage();

	@Override
	public String toString() {
		return "\033[1;91;49merror: \033[0m" + getMessage();
	}
}
