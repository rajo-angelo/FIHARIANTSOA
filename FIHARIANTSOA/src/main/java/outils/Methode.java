package outils;

public class Methode {

	public static String formaterNombre(double d) {
		if(d == (long) d) {
			return String.format("%d", (long) d);
		} else {
			return String.format("%s", d);
		}
	}
}
