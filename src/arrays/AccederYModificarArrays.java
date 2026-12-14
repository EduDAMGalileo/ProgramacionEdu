package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class AccederYModificarArrays {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Creamos un array con 4 posiciones (índices válidos: 0, 1, 2 y 3)
        int[] puntuaciones = {10, 25, 40, 15};

        // ACCEDER (LEER) ELEMENTOS
        // Para leer un dato, indicamos su índice entre corchetes.
        System.out.println("Primer elemento (índice 0): " + puntuaciones[0]);
        System.out.println("Tercer elemento (índice 2): " + puntuaciones[2]);

        // Truco muy útil: acceder siempre al último elemento sin saber el tamaño
        int ultimaPosicion = puntuaciones.length-1;
        System.out.println("Último elemento (índice " + ultimaPosicion + "): " + puntuaciones[ultimaPosicion]);

        
        // MODIFICAR ELEMENTOS
        // Basta con tratar a 'array[indice]' como si fuera una variable normal.
        puntuaciones[1] = 99; // El 25 se sobrescribe con un 99
        puntuaciones[0] = puntuaciones[0] + 5; // Sumamos 5 al primer elemento (ahora vale 15)

        System.out.println("\nDespués de las modificaciones:");
        System.out.println("Índice 0 ahora vale: " + puntuaciones[0]);
        System.out.println("Índice 1 ahora vale: " + puntuaciones[1]);
        System.out.println(puntuaciones);

        //MODIFICAR PIDIENDO POSICIÓN Y VALOR POR TECLADO
        System.out.print("\nElige una posición a modificar (de 0 a " + ultimaPosicion + "): ");
        int pos = teclado.nextInt();

        // Comprobamos que el índice sea válido para evitar el famoso error ArrayIndexOutOfBoundsException
        if (pos >= 0 && pos < puntuaciones.length) {
            System.out.print("Introduce el nuevo valor para la posición " + pos + ": ");
            int nuevoValor = teclado.nextInt();
            puntuaciones[pos] = nuevoValor;
        } else {
            System.out.println("Error: esa posición no existe en el array.");
        }

        // Un pequeño truco para mostrar todo el array:
        System.out.println("\nContenido actual del array: " + Arrays.toString(puntuaciones));

        teclado.close();
    }
}
