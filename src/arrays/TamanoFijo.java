package arrays;

import java.util.Arrays;

public class TamanoFijo {

    /**
     * Muestra la diferencia entre lo que el programa considera válido (hasta 'tam')
     * y lo que realmente hay en la memoria física del array (capacidad total).
     */
    static void mostrarEstado(int[] datos, int tam) {
        System.out.print("  Datos válidos:  [");
        for (int i = 0; i < tam; i++) { // OJO: el límite es 'tam', NO 'datos.length'
            System.out.print(datos[i]);
            if (i < tam - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]  (tam = " + tam + ", capacidad = " + datos.length + ")");
        System.out.println("  Memoria física: " + Arrays.toString(datos));
    }

    public static void main(String[] args) {

        System.out.println("--- 15.1. AÑADIR AL FINAL ---");
        int[] datos = new int[5]; // Capacidad: 5 huecos
        int tam = 0;              // Tamaño real: de momento, 0 elementos válidos

        // Para añadir al final: escribir en la primera libre (tam) e incrementar tam
        datos[tam] = 7;  tam++;
        datos[tam] = 3;  tam++;
        datos[tam] = 9;  tam++;

        mostrarEstado(datos, tam);

        System.out.println("\n--- 15.2. ELIMINAR POSICIÓN 0 (el 7) ---");
        int pos = 0;
        for (int i = pos; i < tam - 1; i++) {
            datos[i] = datos[i + 1];
        }
        tam--;

        mostrarEstado(datos, tam);

        System.out.println("\n--- 15.3. SEGUIMOS AÑADIENDO HASTA LLENAR Y AMPLIAR ---");
        int[] nuevosValores = {12, 15, 20, 99};

        for (int valor : nuevosValores) {
            if (tam == datos.length) { // ¡Array lleno!
                System.out.println("  >> ¡Array lleno (tam=" + tam + ")! Ampliando capacidad de "
                        + datos.length + " a " + (datos.length * 2) + "...");
                // El array antiguo queda sin referencias y lo limpiará el recolector de basura
                datos = Arrays.copyOf(datos, datos.length * 2);
            }

            datos[tam] = valor;
            tam++;
        }

        mostrarEstado(datos, tam);
        // ¡Acabamos de implementar a mano el funcionamiento interno de ArrayList!
    }
}