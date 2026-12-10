package ejercicios.bloque6;

import java.util.Arrays;
import java.util.Scanner;

public class Ej6_22_SumarArray {
	
	static int sumaArray(int[] num) {
		int suma=0;
		for(int n : num) {
			//System.out.println("Voy a sumar: " + n);
			suma=suma+n;
		}
			
		return suma;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Cuántos números me vas a dar?");
		int tamano=sc.nextInt();
		int[] numeros = new int[tamano];
		System.out.println(Arrays.toString(numeros));
		
		//Rellenenamos el array
		for(int i=0; i<numeros.length;i++) {
			numeros[i]=sc.nextInt();
		}
		
		System.out.println(Arrays.toString(numeros));
		
		System.out.println(sumaArray(numeros));
		
		
		sc.close();
		
	}

}
