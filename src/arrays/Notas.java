package arrays;

import java.util.Scanner;

public class Notas {
	public static void main(String[] args) {
		//Necesito guardar de algun modo la nota de los alumnos de DAW
		Scanner sc = new Scanner(System.in);
		int[] notas = new int[5];
		//System.out.println(notas.length);
		
		for (int i =0; i< notas.length;i++) {
			System.out.println(notas[i]);
		}
		for (int i=0; i< notas.length ; i++) {
			notas[i]=sc.nextInt();
		}
		//Ahora ya hay datos en el array
		for (int i =0; i< notas.length;i++) {
			System.out.println(notas[i]);
		}
		
		System.out.println(notas);
		
		//Un array se puede inicializar con valores
		String[] colores = {"verde", "azul", "rojo", "amarillo"};
		
		//2colores[5]="negro";
		
		//bucle tradicional
		for (int i=0; i<colores.length;i++) {
			System.out.println(colores[i]);
		}
		
		//bucle foreach
		for(String color : colores) {
			System.out.println(color);
		}
		
		String[] colours = colores;
		System.out.println(colours + " " + colores);
		System.out.println (colours[3]);
		colours[3]="negro";
		System.out.println (colores[3]);

	}

}
