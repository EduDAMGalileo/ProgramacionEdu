package laboratorios.metodos;

import java.util.Scanner;

public class Ticket {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Precio del producto 1: ");
		double precio1 = sc.nextDouble();
		int unidades1;
		do {
			System.out.print("Unidades del producto 1 (1-20): ");
			unidades1 = sc.nextInt();
		} while (unidades1 < 1 || unidades1 > 20);

		System.out.print("Precio del producto 2: ");
		double precio2 = sc.nextDouble();
		int unidades2;
		do {
			System.out.print("Unidades del producto 2 (1-20): ");
			unidades2 = sc.nextInt();
		} while (unidades2 < 1 || unidades2 > 20);

		System.out.print("Precio del producto 3: ");
		double precio3 = sc.nextDouble();
		int unidades3;
		do {
			System.out.print("Unidades del producto 3 (1-20): ");
			unidades3 = sc.nextInt();
		} while (unidades3 < 1 || unidades3 > 20);

		double subtotal1 = precio1 * unidades1;
		double subtotal2 = precio2 * unidades2;
		double subtotal3 = precio3 * unidades3;

		System.out.println();
		System.out.printf("%-12s %3d x %7.2f = %8.2f%n",
				"Producto 1", unidades1, precio1, subtotal1);
		System.out.printf("%-12s %3d x %7.2f = %8.2f%n",
				"Producto 2", unidades2, precio2, subtotal2);
		System.out.printf("%-12s %3d x %7.2f = %8.2f%n",
				"Producto 3", unidades3, precio3, subtotal3);

		double suma = subtotal1 + subtotal2 + subtotal3;
		double descuento = 0;
		if (suma > 50) {
			descuento = suma * 0.10;
		}
		double base = suma - descuento;
		double iva = base * 0.21;

		System.out.println("------------------------------------------");
		System.out.printf("%-32s %8.2f%n", "Suma", suma);
		System.out.printf("%-32s %8.2f%n",
				"Descuento (10 % desde 50)", descuento);
		System.out.printf("%-32s %8.2f%n", "IVA (21 %)", iva);
		System.out.printf("%-32s %8.2f%n", "TOTAL", base + iva);
	}
}
