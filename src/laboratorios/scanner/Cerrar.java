package laboratorios.scanner;

import java.util.Scanner;

public class Cerrar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Primer numero: ");
		int a = sc.nextInt();
		sc.close();

		Scanner otro = new Scanner(System.in);
		System.out.print("Segundo numero: ");
		int b = otro.nextInt();
		System.out.println(a + b);
	}
}
