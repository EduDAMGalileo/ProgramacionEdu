package ejercicios.bloque6;

import java.util.Arrays;
import java.util.Random;

public class Ej6_35_FrecuenciaDosDados {
	
	static int lanzarDados() {
		Random rand = new Random();
		int dado1 = rand.nextInt(6)+1;
		int dado2 = rand.nextInt(6)+1;

		return dado1+dado2;
	}
	
	static void dibujarHistograma(int[] arr) {
		for(int i=0; i<arr.length;i++) {
			//System.out.println((i+2) + ": \t" + "*".repeat(arr[i]/100));
			System.out.print((i+2) + ": \t");
			int numAsteriscos=arr[i]/100;
			for (int j=1;j<=numAsteriscos;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		int[] sumaDados = new int[11];
		System.out.println(Arrays.toString(sumaDados));
		for (int i=1; i<10000; i++) {
			//Como el array empieza en cero y lo que yo quiero guardar empieza en 2
			sumaDados[lanzarDados()-2]++;
		}
		System.out.println(Arrays.toString(sumaDados));
		dibujarHistograma(sumaDados);
		
	}

}
