package arrays;

import java.util.Arrays;

public class TrampaForEach {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};

        System.out.println("Array original: " + Arrays.toString(numeros));

        System.out.println("\n--- INTENTO 1: Intentando duplicar con 'for-each' ---");

        for (int num : numeros) {
            num = num * 2; 
            System.out.println("Dentro del bucle, la copia 'num' vale: " + num);
        }

        System.out.println("Después del for-each, 'numeros' sigue siendo: " + Arrays.toString(numeros));


        System.out.println("\n--- INTENTO 2: Duplicando con 'for' clásico ---");

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] * 2;
        }

        System.out.println("Después del for clásico, 'numeros' SÍ cambia: " + Arrays.toString(numeros));
    }
}