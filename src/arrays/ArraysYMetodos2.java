package arrays;

import java.util.Arrays;

public class ArraysYMetodos2 {


    static void reemplazar(int[] arr) {
        arr = new int[]{99, 99, 99};
        System.out.println("Dentro de reemplazar(), 'arr' vale: " + Arrays.toString(arr));
    }


    static int[] cuadrados(int[] arr) {
        int[] resultado = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            resultado[i] = arr[i] * arr[i];
        }
        return resultado;
    }

    static void duplicarEnElSitio(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }

    public static void main(String[] args) {

        System.out.println("--- 9.2. REASIGNAR EL PARÁMETRO ---");
        int[] numeros = {1, 2, 3};
        reemplazar(numeros);
        System.out.println("En main, 'numeros' sigue siendo:    " + Arrays.toString(numeros));

        System.out.println("\n--- 9.3. DEVOLVER UN ARRAY NUEVO ---");
        int[] base = {1, 2, 3, 4};
        int[] c = cuadrados(base);
        System.out.println("Original 'base' (intacto): " + Arrays.toString(base));
        System.out.println("Nuevo array 'c':           " + Arrays.toString(c));

        System.out.println("\n--- 9.4. MODIFICAR EN EL SITIO (EFECTO SECUNDARIO) ---");
        duplicarEnElSitio(base);
        System.out.println("Original 'base' tras duplicarEnElSitio: " + Arrays.toString(base));
    }
}