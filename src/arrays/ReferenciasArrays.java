package arrays;
import java.util.Arrays;

public class ReferenciasArrays {
    public static void main(String[] args) {


        System.out.println("--- 8.1. ALIAS CON '=' ---");
        int[] original = {1, 2, 3, 4, 5};
        int[] copia = original;

        copia[0] = 99;

       
        System.out.println("original[0]: " + original[0]);
        System.out.println("original: " + Arrays.toString(original));
        System.out.println("copia:    " + Arrays.toString(copia));


        System.out.println("\n--- 8.2. COPIAR DE VERDAD ---");
        original[0] = 1; 

        int[] copia1 = Arrays.copyOf(original, original.length);
        int[] copia2 = new int[original.length];
        
        for (int i = 0; i < original.length; i++) {
            copia2[i] = original[i];
        }

        copia1[0] = 99;

        System.out.println("original[0]: " + original[0]);
        System.out.println("original: " + Arrays.toString(original));
        System.out.println("copia1:   " + Arrays.toString(copia1));
        System.out.println("copia2:   " + Arrays.toString(copia2));


        System.out.println("\n--- 8.3. COMPARAR ARRAYS ---");
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        System.out.println("a == b:              " + (a == b));          
        System.out.println("a.equals(b):         " + a.equals(b));   
        System.out.println("Arrays.equals(a, b): " + Arrays.equals(a, b)); 

        System.out.println("\n¿'original' y 'copia' (alias) son el mismo array?:  " + (original == copia));
        System.out.println("¿'original' y 'copia1' (copyOf) son el mismo array?: " + (original == copia1));
    }
}