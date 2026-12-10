package laboratorios.metodos;

import java.util.Scanner;

public class Carrera {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("=== Inscripcion: 10 km de la ciudad ===");

		int edad;
		do {
			System.out.print("Edad: ");
			edad = sc.nextInt();
			if (edad < 16 || edad > 99) {
				System.out.println("Valor no valido.");
			}
		} while (edad < 16 || edad > 99);

		int dorsal;
		do {
			System.out.print("Dorsal: ");
			dorsal = sc.nextInt();
			if (dorsal < 1 || dorsal >= 500) {
				System.out.println("Valor no valido.");
			}
		} while (dorsal < 1 || dorsal >= 500);

		int minutos;
		do {
			System.out.print("Minutos: ");
			minutos = sc.nextInt();
			if (minutos < 0 || minutos > 180) {
				System.out.println("Valor no valido.");
			}
		} while (minutos < 0 || minutos > 180);

		int segundos;
		do {
			System.out.print("Segundos: ");
			segundos = sc.nextInt();
			if (segundos < 0 || segundos > 59) {
				System.out.println("Valor no valido.");
			}
		} while (segundos < 0 || segundos > 59);

		String categoria;
		if (edad < 20) {
			categoria = "Junior";
		} else if (edad < 40) {
			categoria = "Senior";
		} else if (edad < 50) {
			categoria = "Veterano A";
		} else {
			categoria = "Veterano B";
		}

		int total = minutos * 60 + segundos;
		System.out.println();
		System.out.println("Dorsal " + dorsal + " - Categoria " + categoria);
		System.out.println("Tiempo: "
				+ total / 60 + " min " + total % 60 + " s");

		int ritmo = total / 10;
		System.out.println("Ritmo: "
				+ ritmo / 60 + " min " + ritmo % 60 + " s por km");

		int limite = 90 * 60;
		if (total <= limite) {
			int margen = limite - total;
			System.out.println("Dentro del tiempo limite. Margen: "
					+ margen / 60 + " min " + margen % 60 + " s");
		} else {
			System.out.println("Fuera del tiempo limite.");
		}
	}
}
