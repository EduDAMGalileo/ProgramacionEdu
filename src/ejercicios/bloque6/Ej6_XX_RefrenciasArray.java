package ejercicios.bloque6;

import java.util.Arrays;

public class Ej6_XX_RefrenciasArray {
	public static void main(String[] args) throws InterruptedException {
		int[] arr1 = {7,6,8,9,15};
		int[] arr2 = new int[arr1.length];
		
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		
		System.out.println(arr1);
		System.out.println(arr2);
		arr2=arr1;
		System.out.println(arr1);
		System.out.println(arr2);
		
		System.out.println("Si modifico tanto con arr1 como con arr2 se modifica el mismo array");
		
		arr1[0]=2;
		arr2[3]=4;
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		
		int[] arr3 = new int[arr1.length];
		System.out.println(arr3);
		System.out.println("Vamos a copiar el arr1 en el aar4 y que sean independientes");
		
		for(int i=0; i< arr1.length;i++) {
			System.out.println("Copiando el " + arr1[i]);
			
			arr3[i]=arr1[i];
		}
		
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr2));
		System.out.println(arr1);
		System.out.println(arr3);
		arr1[0]=14;
		arr3[3]=26;
		System.out.println(Arrays.toString(arr1));
		System.out.println(Arrays.toString(arr3));
		
	}
	

}

