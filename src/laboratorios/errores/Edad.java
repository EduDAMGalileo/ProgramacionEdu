package laboratorios.errores;

import java.util.Scanner;

public class Edad {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Edad: ");
		int edad = sc.nextInt();
		System.out.println("El año que viene tendrás " + (edad + 1));
	}
}

