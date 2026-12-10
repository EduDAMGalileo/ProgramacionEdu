package laboratorios.scanner;

import java.util.Scanner;

public class Saludo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Edad: ");
		int edad = sc.nextInt();
		System.out.print("Nombre completo: ");
		String nombre = sc.nextLine();
		System.out.println("Hola, " + nombre + ". Tienes " + edad + " años.");
	}
}
