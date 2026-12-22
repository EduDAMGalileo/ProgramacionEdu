package ejercicios.bloque6;

import java.util.Arrays;
import java.util.Scanner;

public class Ej6_36_LetraFrecuente {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Escribe una frase");
		//Paso toda la frase a minúsculas
		String frase = sc.nextLine().toLowerCase();
		//La 'a' la posción 0 y la 'z' la posicion 25
		int[] contarCaracteres = new int[26];
		System.out.println(Arrays.toString(contarCaracteres));

		//Vamos a recorrer la fase, caracter a caracter
		for (int i=0; i<frase.length();i++){
			//Antes de tocar el array, tenemos que ver si estamos entre la a y la z;
			char c=frase.charAt(i);
			if (c>='a' && c <='z') {
				int posicion=c-'a';
				contarCaracteres[posicion]++;
			}

		}
		System.out.println(Arrays.toString(contarCaracteres));
		
		//Ahora que tenemos el array relleno, busco el número más grande
		int maximo=0;
		char letra=' ';
		for (int i=0; i<contarCaracteres.length;i++ ) {
			if(contarCaracteres[i]>maximo) {
				maximo=contarCaracteres[i];
				letra=(char)(i+'a');
			}
			System.out.println("La " + (char)(i+'a') + " aparece " 
			+ contarCaracteres[i] + ((contarCaracteres[i]==1)?  " vez" :" veces"));
		}
		System.out.println("La letra que más aparece, aparece " + maximo + " veces");
		System.out.println("Esa letra es la " + letra);
		
	}

}
