package laboratorios.bucles;

import java.util.Scanner;

public class NotasMal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Cuantos alumnos? ");
		int n = sc.nextInt();

		double suma = 0;
		for (int i = 1; i <= n; i++) {
			suma = 0;
			System.out.print("Nota " + i + ": ");
			double nota = sc.nextDouble();
			suma = suma + nota;
		}

		System.out.printf("Media: %.2f%n", suma / n);
	}
}
