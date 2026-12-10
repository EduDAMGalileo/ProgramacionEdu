package arrays;
import java.util.Scanner;

public class RecorriendoArrays {
    public static void main(String[] args) {

        // =========================================================================
        // RECORRER UN ARRAY CON 'for'
        // =========================================================================
        double[] notas = {7.5, 4.0, 9.0, 6.5, 5.0, 8.5};

        System.out.println("--- RECORRIDO NORMAL ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Alumno %d: %.1f%n", i + 1, notas[i]);
        }


        // =========================================================================
        // RECORRER HACIA ATRÁS
        // Cambian las TRES partes del 'for' a la vez:
        //   1. Empezamos en el último índice válido: notas.length - 1
        //   2. Continuamos mientras el índice no sea negativo: i >= 0
        //   3. Decrementamos en cada vuelta: i--
        // =========================================================================
        System.out.println("\n--- RECORRIDO HACIA ATRÁS ---");
        for (int i = notas.length - 1; i >= 0; i--) {
            System.out.println(notas[i]);
        }


        // =========================================================================
        // RELLENAR DESDE TECLADO
        // =========================================================================
        System.out.println("\n--- RELLENAR DESDE TECLADO ---");
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos alumnos? ");
        int n = sc.nextInt();

        // Reutilizamos la variable 'notas' para crear un nuevo array de tamaño 'n'.
        notas = new double[n];

        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Nota del alumno %d: ", i + 1);
            notas[i] = sc.nextDouble();
        }


        // =========================================================================
        // COMPROBAR LO GUARDADO (con 'for-each')
        // Útil para verificar que los datos introducidos por teclado se han guardado bien.
        // =========================================================================
        System.out.println("\n--- NOTAS GUARDADAS ---");
        for (double nota : notas) {
            System.out.printf("%.1f  ", nota);
        }
        System.out.println();

        sc.close();
    }
}