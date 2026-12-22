package ejercicios.bloque6;

import java.util.Arrays;
import java.util.Scanner;

public class Ej6_31_ArrayNombres {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] nombres = {"Paco", "Ana", "Pepe", "Juan", "Carlos", "Laura"};
		System.out.println("Dime un nombre y te digo si está en la lista");
		String nom = sc.nextLine();
		
		boolean encontrado=false;
		for (int i=0; i<nombres.length ;i++) {
			if (nombres[i].equalsIgnoreCase(nom)) {
				encontrado=true;
				System.out.println("El nombre está en la lista, en la posición " + i);
				break;
			} 
		}
		
		if (!encontrado) {
			System.out.println("El nombre NO está en la lista");
		}

		String todosJuntos = Arrays.toString(nombres);
		if(todosJuntos.toLowerCase().contains(nom.toLowerCase())) {
			System.out.println("El nombre está en la lista");
		} else {
			System.out.println("El nombre NO está en la lista");
		}
		
		
		
	}

}
