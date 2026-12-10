package laboratorios.errores;

import java.util.Scanner;

public class Nivel {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int puntos=sc.nextInt();
		String nivel = null;
		if (puntos >= 100) {
		    nivel = "oro";
		} else if (puntos >= 50) {
		    nivel = "plata";
		}
		System.out.println("Nivel: " + nivel);

	}

}
