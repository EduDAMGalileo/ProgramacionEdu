package laboratorios.bucles;

import java.util.Scanner;

public class NotasN {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Cuantos alumnos? ");
		int n = sc.nextInt();

		double suma = 0;
		double maxima = 0;
		for (int i = 1; i <= n; i++) {
			System.out.print("Nota " + i + ": ");
			double nota = sc.nextDouble();
			suma = suma + nota;
			if (nota > maxima) {
				maxima = nota;
			}
		}

		System.out.printf("Media: %.2f%n", suma / n);
		System.out.printf("Nota maxima: %.2f%n", maxima);
	}
}
