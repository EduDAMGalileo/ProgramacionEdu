package arrays;

public class ArrayExcepcion {
    public static void main(String[] args) {
        // Array de longitud 3 -> los índices válidos son SIEMPRE de 0 a (length - 1), es decir: 0, 1 y 2.
        int[] nums = {10, 20, 30};

        System.out.println("Longitud del array: " + nums.length);
        System.out.println("Elemento en índice 0: " + nums[0]); // 10
        System.out.println("Elemento en índice 2: " + nums[2]); // 30 (último válido)

        // EL ERROR POR EXCELENCIA: intentar acceder a la posición igual a la longitud
        // Es muy común confundir "tamaño 3" con "posición 3".
        System.out.println("Intentando acceder al índice 3...");
        // ¡AQUÍ SE DETIENE EL PROGRAMA!
        System.out.println(nums[3]); 

        // Esta línea NUNCA se ejecutará porque el programa ha "muerto" en la línea del error
        System.out.println("Esta frase jamás saldrá por pantalla.");


        /* =========================================================================
         * OTROS DOS CLÁSICOS QUE PROVOCAN EL MISMO ERROR
         * (Comenta la línea de 'nums[3]' arriba y descomenta uno de estos para probar)
         * ========================================================================= */

        // CASO A: Usar un índice negativo (por ejemplo, restando demasiado)
        // System.out.println(nums[-1]); // Index -1 out of bounds for length 3

        // CASO B: El fallo número 1 en los exámenes -> poner '<=' en el bucle for
        /*
        for (int i = 0; i <= nums.length; i++) {
            System.out.println("Vuelta " + i + ": " + nums[i]);
            // Imprimirá el 0, el 1, el 2... y al llegar a i=3, ¡BOOM!
        }
        */
    }
}