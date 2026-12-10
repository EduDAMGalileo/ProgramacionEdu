package laboratorios.scanner;

import java.util.Scanner;

public class Dos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Escribe dos numeros: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("Suma: " + (a + b));
	}
}
