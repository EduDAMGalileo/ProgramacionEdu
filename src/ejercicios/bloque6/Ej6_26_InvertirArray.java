package ejercicios.bloque6;

import java.util.Arrays;

public class Ej6_26_InvertirArray {
	public static void main(String[] args) {
		String[] array = {"Hola", "mundo", "qué", "tal", "?"};
		String[] arrayInvertido = new String[array.length];
 		System.out.println(Arrays.toString(array));
 		System.out.println(Arrays.toString(arrayInvertido));
 		
 		for (int i=0; i<array.length;i++) {
 			arrayInvertido[arrayInvertido.length-1-i]=array[i];
 		}
 		System.out.println(Arrays.toString(array));
 		System.out.println(Arrays.toString(arrayInvertido));
 		
 		
 		String[] arrayUnico = {"Me", "van", "a", "dar", "la", "vuelta"};
		System.out.println(Arrays.toString(arrayUnico));
 		for (int i=0; i<arrayUnico.length/2;i++) {
 			String aux;
 			aux=arrayUnico[i];
 			arrayUnico[i]=arrayUnico[arrayUnico.length-1-i];
 			arrayUnico[arrayUnico.length-1-i]=aux;
 		}
 		System.out.println(Arrays.toString(arrayUnico));
	}

}

