package laboratorios.tiposCast;

import java.util.Scanner;

public class CalculadoraNotas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Puntos obtenidos: ");
		int obtenidos = sc.nextInt();
		System.out.print("Puntos maximos: ");
		int maximos = sc.nextInt();

		double porcentaje = (double )obtenidos / maximos * 100;
		double nota = (double) obtenidos * 10 / maximos;
		int boletin = (int) Math.round(nota);

		System.out.printf("Porcentaje: %.1f %%%n", porcentaje);
		System.out.printf("Nota: %.2f%n", nota);
		System.out.println("Boletin: " + boletin);
	}
}
