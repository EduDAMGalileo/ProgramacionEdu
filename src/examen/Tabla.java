package examen;

import java.util.Scanner;

public class Tabla {
	public static void main (String[] args) {
		Scanner sc= new Scanner (System.in);
		System.out.println("Introduce el número de filas y columnas de la tabla: ");
		int dimension = sc.nextInt();
		
		//Codigo aquí
		for (int f=0; f<dimension; f++) {
			for (int c=0; c<dimension; c++) {
				//Si la fila es igual a la columna estoy en el medio
				if (f==c) {
					System.out.print("X\t");	
				} else if(f < c) {
					System.out.print(f+c+ "\t");
				} else {
					System.out.print(f*c+ "\t");
				}
					
				
			}
			//Cuando acabo una fila salto de línea
			System.out.println();
		}

		sc.close();
		
	}


}