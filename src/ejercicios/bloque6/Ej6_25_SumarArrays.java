package ejercicios.bloque6;

import java.util.Arrays;

public class Ej6_25_SumarArrays {
	public static void main(String[] args) {
		int[] arrayA = new int[5];
		int[] arrayB = new int[5];
		int[] arrayC = new int[5];
		
		for (int i = 0; i < arrayA.length; i++) {
			arrayA[i]=i;
		}
		
		for (int i = 0; i <arrayB.length; i++) {
			arrayB[i]=i*i;
		}
		
		System.out.println(Arrays.toString(arrayA));
		System.out.println(Arrays.toString(arrayB));
		
		for(int i = 0; i <arrayC.length; i++) {
			arrayC[i]=arrayA[i]+arrayB[i];
		}
		System.out.println(Arrays.toString(arrayC));
	}

}

