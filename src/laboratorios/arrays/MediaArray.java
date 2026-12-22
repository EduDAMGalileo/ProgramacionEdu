package laboratorios.arrays;

import java.util.Scanner;

public class MediaArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Cuantos alumnos? ");
		int n = sc.nextInt();
		double[] notas = new double[n];

		for (int i = 0; i < notas.length; i++) {
			System.out.print("Nota " + (i + 1) + ": ");
			notas[i] = sc.nextDouble();
		}

		double suma = 0;
		for (int i = 0; i < notas.length; i++) {
			suma = suma + notas[i];
		}
		double media = suma / notas.length;
		System.out.printf("Media: %.2f%n", media);

		System.out.println("Por encima de la media:");
		for (int i = 0; i < notas.length; i++) {
			if (notas[i] > media) {
				System.out.println("  Alumno " + (i + 1) + ": " + notas[i]);
			}
		}
	}
}
