package examen;

import java.util.Scanner;

public class NumerosRefactorizables {

	public static boolean esRefactorizable(int numero) {
		int numDivisores=0;
		//Recorrer los números a ver si son divisores
		for(int i=1; i<=numero;i++) {
			if (numero%i==0) {
				//Es divisor
				numDivisores++;
			}
		}
		//Cuando llegamos aquí, tenemos el número de divisores
		if(numero%numDivisores==0) {
			return true;
		}
		return false;
	}

	public static int siguienteRefactorizable(int numero) {
		do
		{
			numero++;
		}while(!esRefactorizable(numero));

		return numero;
	}

	public static void main(String[] args) {
		//NO TOCAR NADA DE ESTE CÓDIGO
		Scanner scanner = new Scanner(System.in);
		System.out.println("Introduce una serie de números separados por comas (ej: 12, 10, 13, 24):");

		String entrada = scanner.nextLine();
		String[] numerosComoTexto = entrada.split(",");

		System.out.println("\n--- Analizando los números ---");

		for (String texto : numerosComoTexto) {
			String textoLimpio = texto.trim();
			try {
				int numero = Integer.parseInt(textoLimpio);

				if (esRefactorizable(numero)) {
					System.out.print("El número " + numero + " SÍ es refactorizable.");
				} else {
					System.out.print("El número " + numero + " NO es refactorizable.");
				}
				System.out.println(" El siguiente refactorizable es el " + siguienteRefactorizable(numero) + ".");

			} catch (NumberFormatException e) {
				System.err.println("'" + textoLimpio + "' no es un número válido y ha sido ignorado.");
			}
		}

		scanner.close();
		System.out.println("\n--- Análisis completado ---");
	}

}