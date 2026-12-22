package arrays;

import java.util.List;
import java.util.ArrayList;

public class ConociendoArrayList {

	public static void main(String[] args) {
		//Declarando un ArrayList vacío
		List<String> nombres = new ArrayList<>();
		
		//Añadir elementos (al final)
		nombres.add("Eduardo");
		
		//Recuperar elementos
		System.out.println(nombres.get(0));
		
		//Añadimos otro
		nombres.add("Jaime");
		System.out.println(nombres.get(1));
		
		//Se pueden contar los elementos
		System.out.println("Tenemos: " + nombres.size() + " elementos");
		
		//Se pueden recorrer con un bucle foreach
		for (String nombre : nombres) {
			System.out.println( nombre);
		}
		
		System.out.println("\n");
		
		//O con el for tradicional
		for (int i=0; i<nombres.size(); i++) {
			System.out.println(nombres.get(i));
		}
		

	}

}
