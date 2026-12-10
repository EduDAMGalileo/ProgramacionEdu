package laboratorios.scanner;

import java.util.Scanner;

public class Altura {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Altura en metros: ");
		double altura = sc.nextDouble();
		System.out.println(altura);
		System.out.printf("%.2f%n", altura);
	}
}
