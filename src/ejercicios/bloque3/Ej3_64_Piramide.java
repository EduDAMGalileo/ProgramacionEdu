package ejercicios.bloque3;

import java.util.Scanner;

public class Ej3_64_Piramide {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Dame un número te pinto un triángulo rectangulo: ");
		int numero = sc.nextInt();
		
		for (int i=1; i<=numero;i++) {
			for (int j=1; j<=numero-i;j++) {
				System.out.print(" ");
			}
			for (int k=1; k<=i+(i-1);k++) {
				System.out.print("*");
			}
			System.out.println();

		}
	}

}
