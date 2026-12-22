package ejercicios.bloque6;

import java.util.Arrays;
import java.util.Scanner;

public class EJ6_XX_ArrayInfinito {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] numeros= new int[5];
		int espaciosOcupados=0;
		int opcion;
		do {
			mostrarMenu();
			opcion=sc.nextInt();
			switch(opcion) {
			case 1:
				//Ir rellenando el array, en la siguiente posición libre
				System.out.println("Dame un número entero");
				int num=sc.nextInt();
				if(espaciosOcupados>=numeros.length) {
					numeros=redimensionarArray(numeros);
				}
				numeros[espaciosOcupados]=num;
				espaciosOcupados++;
				break;
			case 2:
				System.out.println(Arrays.toString(numeros) + "\n");
				break;
			case 3:
				System.out.println("Hasta la próxima!!");
				break;
			default : 
				System.out.println("Opción no válida!!");
			}
			
		}while (opcion!=3);
		
	}

	static int[] redimensionarArray(int[] numeros) {
		int[] arr = new int[numeros.length+numeros.length/2];
		for (int i=0; i<numeros.length;i++) {
			arr[i]=numeros[i];
		}

		return arr;
	}

	static void mostrarMenu() {
		System.out.println("Elige una opción:");
		System.out.println("1-Insertar elemento");
		System.out.println("2-Mostrar array");
		System.out.println("3-Salir");
		
		
	}

}
