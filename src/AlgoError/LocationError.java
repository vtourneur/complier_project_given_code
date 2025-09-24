package AlgoError;

import Algo.Location;

public abstract class LocationError extends Error {
	private Location location;

	public LocationError(Location location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return location + ": \033[1;91;49merror: \033[0m" + getMessage();
	}
}
