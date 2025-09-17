package Bind;

import java.util.Map;
import java.util.HashMap;

public class Environment<T> {

	private Map<String, T> declarations;

	public Environment() {
		declarations = new HashMap<String, T>();
	}

	public T get(String id) {
		return declarations.get(id);
	}

	public T put(String id, T element) {
		return declarations.put(id, element);
	}
}
