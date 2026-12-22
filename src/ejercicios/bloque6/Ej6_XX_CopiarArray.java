package ejercicios.bloque6;

import java.util.Arrays;

public class Ej6_XX_CopiarArray {

	
	public static void main(String[] args) {
		int[] notas = {1,2,3,6,7,9,10};
		int[] notasCopia;
		
		//Paso 1, copiar el array en notasCopia
		notasCopia=notas;
		//Paso 2, cambiar la nota que tiene un 3 a un 8, en la copia (solo en la copia)
		notasCopia[2]=8;
		//Paso 3, mostrar los dos arrays
		System.out.println(Arrays.toString(notas));
		System.out.println(Arrays.toString(notasCopia));
		
		System.out.println("String");
		System.out.println("------");
		String nombre="Eduardo";
		System.out.println(nombre);
		cambiarNombre(nombre);
		System.out.println(nombre);
		
		System.out.println("\nArray");
		System.out.println("-----");
		String[] nombres= {"Ana", "Leo", "Edu"};
		System.out.println(nombres[2]);
		cambiarNombre(nombres);
		System.out.println(nombres[2]);
		
		System.out.println("\nStringBuilder");
		System.out.println("-------------");
		StringBuilder nom= new StringBuilder("Eduardo");
		System.out.println(nom);
		cambiarNombre(nom);
		System.out.println(nom);
			
	}
	
	public static void cambiarNombre(StringBuilder nom) {
		nom.append(" Jaime");
	}
	
	
	public static void cambiarNombre(String nombre) {
		nombre="Alberto";
	}
	

	
	public static void cambiarNombre(String[] nombres) {
		nombres[2]="Alberto";
	}
	

}
