package laboratorios.metodos;

import java.util.Scanner;

public class CarreraTerminada {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("=== Inscripcion: 10 km de la ciudad ===");

		int edad = leerEntero(sc, "Edad", 16, 99);
		int dorsal = leerEntero(sc, "Dorsal", 1, 500);
		int minutos = leerEntero(sc, "Minutos", 0, 180);
		int segundos = leerEntero(sc, "Segundos", 0, 59);

		int total = minutos * 60 + segundos;
		System.out.println();
		System.out.println("Dorsal " + dorsal
				+ " - Categoria " + categoria(edad));
		System.out.println("Tiempo: " + formatearTiempo(total));
		System.out.println("Ritmo: " + formatearTiempo(total / 10) + " por km");

		int limite = 90 * 60;
		if (total <= limite) {
			System.out.println("Dentro del tiempo limite. Margen: "
					+ formatearTiempo(limite - total));
		} else {
			System.out.println("Fuera del tiempo limite.");
		}
		sc.close();
	}

	static int leerEntero(Scanner sc, String mensaje, int min, int max) {
		int valor;
		do {
			System.out.print(mensaje + " (" + min + "-" + max + "): ");
			valor = sc.nextInt();
			if (valor < min || valor > max) {
				System.out.println("Debe estar entre " + min
						+ " y " + max + ".");
			}
		} while (valor < min || valor > max);
		return valor;
	}

	static String formatearTiempo(int segundos) {
		int h = segundos / 3600;
		int m = segundos % 3600 / 60;
		int s = segundos % 60;
		return String.format("%02d:%02d:%02d", h, m, s);
	}

	static String categoria(int edad) {
		if (edad < 20) {
			return "Junior";
		} else if (edad < 40) {
			return "Senior";
		} else if (edad < 50) {
			return "Veterano A";
		} else {
			return "Veterano B";
		}
	}
}
