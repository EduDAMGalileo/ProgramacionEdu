package arrays;

import java.util.Arrays;

public class ConociendoLasMatrices {
	public static void main(String[] args) {
		//Una matriz es un array de arrays
		int[][] matriz = new int[8][8];
		
		//Necesito el número de arrays
		for (int f=0; f < matriz.length; f++) {
			System.out.print("Fila " + (f+1) + " ");
			
			//Necesito la longitud de los arrays
			for (int c=0; c < matriz[0].length; c++) {
				System.out.print("Columna " + (c+1) + " ");
			}
			System.out.println();
		}
		
		for (int f=0; f < matriz.length; f++) {
			//Necesito la longitud de los arrays
			for (int c=0; c < matriz[0].length; c++) {
				System.out.print((f+1) + "-" + (c+1) + "\t ");
			}
			System.out.println();
		}
		
		//Vamos a meter los números del 1 al 100
		int[][] num = new int[10][10];
		
		int contador=1;
		for (int i=0; i < num.length; i++) {
			for (int j=0; j < num[0].length; j++) {
				num[i][j]=contador++;
			}
			System.out.println();
		}

		for (int i=0; i < num.length; i++) {
			for (int j=0; j < num[0].length; j++) {
				System.out.print(num[i][j] + "\t");
			}
			System.out.println();
		}
		
		for (int[] array : num) {
			for (int n: array) {
				System.out.print(n + "\t");
			}
			System.out.println();
		}
		
		String[] nombres = {"Edu", "Ardo", "Jaime"};
		
		for (String s : nombres) {
			System.out.print(s + "\t");
		}
		
		System.out.println("\n\n");
		
		int[][] distintos = {{1,2,3},{4},{6,7,8,9,10}};
		
		for (int i=0; i < distintos.length; i++) {
			for (int j=0; j < distintos[i].length; j++) {
				System.out.print(distintos[i][j] + "\t");
			}
			System.out.println();
		}
	}

}
