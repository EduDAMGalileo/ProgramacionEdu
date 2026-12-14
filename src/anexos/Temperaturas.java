package anexos;

public class Temperaturas {
	public static void main(String[] args) {
		double[] temperaturas = {12.5, 14.0, 9.5, 11.0};
		double maxima = temperaturas[0];
		for (int i = 1; i <= temperaturas.length; i++) {
			if (temperaturas[i] > maxima) {
				maxima = temperaturas[i];
			}
		}
		System.out.println("Máxima: " + maxima);
	}
}

