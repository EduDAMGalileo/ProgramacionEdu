package examen;

import java.util.Scanner;

public class PanelVuelos {

	// Opción del menú que termina el programa
	private static final int OPCION_SALIR = 4;
	// Un código de vuelo son 2 letras de aerolínea seguidas de 3 o 4 dígitos
	private static final int LETRAS_AEROLINEA = 2;
	private static final int LONGITUD_MINIMA = 5;
	private static final int LONGITUD_MAXIMA = 6;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Introduce el código de vuelo: ");
		String codigo = scanner.nextLine();
		// Quitamos espacios y pasamos a mayúsculas para trabajar siempre igual
		codigo=codigo.trim().toUpperCase();

		System.out.print("Introduce la ciudad de destino: ");
		String destino = scanner.nextLine().trim();

		int opcion = 0;
		while (opcion != OPCION_SALIR) {
			mostrarMenu();
			System.out.print("Elige una opción: ");
			opcion = scanner.nextInt();
			scanner.nextLine();

			switch (opcion) {
				case 1:
					if (esCodigoValido(codigo)) {
						mostrarPartes(codigo);
					} else {
						System.out.println("El código " + codigo + " no es válido: no se puede separar.");
					}
					break;
				case 2:
					if (esCodigoValido(codigo)) {
						System.out.println("El código " + codigo + " es válido.");
					} else {
						System.out.println("El código " + codigo + " NO es válido.");
					}
					break;
				case 3:
					mostrarLineaPanel(codigo, destino);
					break;
				case OPCION_SALIR:
					System.out.println("Saliendo del programa...");
					break;
				default:
					System.out.println("Opción no válida. Inténtalo de nuevo.");
			}
		}

		scanner.close();
	}

	public static void mostrarMenu() {
		System.out.println("\n--- PANEL DE VUELOS ---");
		System.out.println("1. Mostrar aerolínea y número de vuelo.");
		System.out.println("2. Validar el código de vuelo.");
		System.out.println("3. Mostrar la línea del panel.");
		System.out.println(OPCION_SALIR + ". Salir.");
	}

	public static boolean esCodigoValido(String codigo) {
		boolean longitudCorrecta = codigo.length() == LONGITUD_MINIMA || codigo.length() == LONGITUD_MAXIMA;
		if (!longitudCorrecta) {
			return false;
		}
		if (!Character.isLetter(codigo.charAt(0)) || !Character.isLetter(codigo.charAt(1))) {
			return false;
		}
		for (int i = LETRAS_AEROLINEA; i < codigo.length(); i++) {
			if (!Character.isDigit(codigo.charAt(i))) {
				return false;
			} 
		}
		return true;
	}

	public static void mostrarPartes(String codigo) {
		String aerolinea = codigo.substring(0, LETRAS_AEROLINEA);
		String numero = codigo.substring(LETRAS_AEROLINEA, codigo.length());
		System.out.println("Aerolínea: " + aerolinea);
		System.out.println("Número de vuelo: " + numero);
	}

	public static void mostrarLineaPanel(String codigo, String destino) {
		if (destino.isEmpty()) {
			System.out.println(codigo + " >> DESTINO PENDIENTE");
		} else {
			System.out.println(codigo + " >> " + formatoPanel(destino));
		}
	}

	// Pone el texto en mayúsculas y separa sus letras con un espacio,
	// como en los paneles antiguos de los aeropuertos: "Roma" -> "R O M A"
	public static String formatoPanel(String texto) {
		String mayusculas = texto.toUpperCase();
		StringBuilder resultado = new StringBuilder();
		for (int i = 0; i < mayusculas.length(); i++) {
			if (i > 0) {
				resultado.append(' ');
			}
			resultado.append(mayusculas.charAt(i));
		}
		return resultado.toString();
	}
}