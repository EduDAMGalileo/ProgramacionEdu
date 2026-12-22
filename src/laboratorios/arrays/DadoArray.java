package laboratorios.arrays;

import java.util.Random;

public class DadoArray {

	public static void main(String[] args) {
		Random dado = new Random(2026);
		int caras = 6;
		int tiradas = 6000;
		int[] veces = new int[caras + 1];

		for (int i = 0; i < tiradas; i++) {
			int cara = dado.nextInt(1, caras + 1);
			veces[cara]++;
		}

		for (int cara = 1; cara <= caras; cara++) {
			System.out.println("Cara " + cara + ": " + veces[cara]);
		}
	}
}

