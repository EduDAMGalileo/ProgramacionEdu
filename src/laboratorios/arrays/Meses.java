package laboratorios.arrays;

import java.util.Scanner;

public class Meses {

	public static void main(String[] args) {
		String[] nombres = {"enero", "febrero", "marzo", "abril",
				"mayo", "junio", "julio", "agosto",
				"septiembre", "octubre", "noviembre", "diciembre"};
		int[] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

		Scanner sc = new Scanner(System.in);
		System.out.print("Numero de mes (1-12): ");
		int mes = sc.nextInt();
		System.out.println(nombres[mes - 1] + " tiene "
				+ dias[mes - 1] + " dias");
	}
}

