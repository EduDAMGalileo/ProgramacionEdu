package arrays;

import java.util.Arrays;

public class ArraysYMetodos {


    static void duplicarTodos(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2;
        }
    }


    static void intentarDuplicarPrimitivo(int n) {
        n = n * 2;
    }

    public static void main(String[] args) {

        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Array antes de duplicarTodos:   " + Arrays.toString(numeros));
        duplicarTodos(numeros);
        System.out.println("Array después de duplicarTodos: " + Arrays.toString(numeros));


        System.out.println("\n--- COMPARACIÓN CON PRIMITIVOS ---");
        int x = 10;
        intentarDuplicarPrimitivo(x);
        System.out.println("Variable 'x' después del método: " + x);
        intentarDuplicarPrimitivo(numeros[0]);
        System.out.println("numeros[0] tras pasarlo suelto:  " + numeros[0]);
    }
}