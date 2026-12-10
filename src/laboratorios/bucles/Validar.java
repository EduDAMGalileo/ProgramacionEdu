package laboratorios.bucles;

import java.util.Scanner;

public class Validar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double nota;
		do {
			System.out.print("Nota (0-10): ");
			nota = sc.nextDouble();
		} while (nota < 0 || nota > 10);
		System.out.println("Do-while: " + nota);

		System.out.print("Nota (0-10): ");
		double nota2 = sc.nextDouble();
		while (nota2 < 0 || nota2 > 10) {
			System.out.print("Nota (0-10): ");
			nota2 = sc.nextDouble();
		}
		System.out.println("While: " + nota2);
	}
}
