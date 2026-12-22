package laboratorios.arrays;

import java.util.Scanner;

public class Media5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nota 1: ");
		double n1 = sc.nextDouble();
		System.out.print("Nota 2: ");
		double n2 = sc.nextDouble();
		System.out.print("Nota 3: ");
		double n3 = sc.nextDouble();
		System.out.print("Nota 4: ");
		double n4 = sc.nextDouble();
		System.out.print("Nota 5: ");
		double n5 = sc.nextDouble();

		double media = (n1 + n2 + n3 + n4 + n5) / 5;
		System.out.printf("Media: %.2f%n", media);

		System.out.println("Por encima de la media:");
		if (n1 > media) {
			System.out.println("  Alumno 1: " + n1);
		}
		if (n2 > media) {
			System.out.println("  Alumno 2: " + n2);
		}
		if (n3 > media) {
			System.out.println("  Alumno 3: " + n3);
		}
		if (n4 > media) {
			System.out.println("  Alumno 4: " + n4);
		}
		if (n5 > media) {
			System.out.println("  Alumno 5: " + n5);
		}
	}
}
