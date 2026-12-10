package arrays;

import java.util.Arrays; // Obligatorio para usar los métodos estáticos de Arrays

public class ClaseArrays {
    public static void main(String[] args) {

        System.out.println("--- 13.1. IMPRIMIR ARRAYS Y LA EXCEPCIÓN char[] ---");
        int[] nums = {3, 1, 4, 1, 5};

        // Imprimir directamente muestra el tipo ([I = array de int) + identificador del objeto
        System.out.println("Directo:    " + nums);                   
        System.out.println("toString(): " + Arrays.toString(nums)); 

        // LA EXCEPCIÓN: char[] tiene una sobrecarga especial en println(char[])
        char[] letras = {'h', 'o', 'l', 'a'};
        System.out.print("println(letras) solo:       ");
        System.out.println(letras); 

        // ¡Sorpresa! Al concatenar con "+", ya NO se llama a println(char[]),
        // sino a println(String), y vuelve a salir [C@...
        System.out.println("Concatenado con texto:      " + letras);
        System.out.println("Con Arrays.toString(letras):" + Arrays.toString(letras));


        // --- SORT (Ordena modificando el array original) ---
        System.out.println("\n--- SORT ---");
        int[] a = {5, 2, 8};
        Arrays.sort(a); 
        System.out.println("sort completo:        " + Arrays.toString(a)); 

        int[] b = {5, 2, 8, 1, 9, 3};
        Arrays.sort(b, 1, 4);
        System.out.println("sort tramo [1, 4):    " + Arrays.toString(b));

        // TRUCO: Ordenar SIN perder el orden original (copyOf + sort)
        int[] original = {40, 10, 30, 20};
        int[] ordenado = Arrays.copyOf(original, original.length);
        Arrays.sort(ordenado);
        System.out.println("original intacto:     " + Arrays.toString(original));
        System.out.println("copia ordenada:       " + Arrays.toString(ordenado)); 


        // --- FILL (Rellena con un valor fijo) ---
        System.out.println("\n--- FILL ---");
        int[] c = new int[5];
        Arrays.fill(c, -1); 
        System.out.println("fill completo (-1):   " + Arrays.toString(c));

        int[] d = {1, 2, 3, 4, 5};
        Arrays.fill(d, 1, 4, 99); 
        System.out.println("fill tramo [1, 4):    " + Arrays.toString(d)); 


        // --- COPYOF y COPYOFRANGE (Crean arrays nuevos) ---
        System.out.println("\n--- COPYOF Y COPYOFRANGE ---");
        int[] base = {10, 20, 30};
        // Si el nuevo tamaño es mayor, rellena el resto con el valor por defecto (0)
        int[] ampliado = Arrays.copyOf(base, 5);
        System.out.println("copyOf tamaño 5:      " + Arrays.toString(ampliado));

        int[] serie = {10, 20, 30, 40, 50};
        // Extrae índices 1, 2 y 3 (4 - 1 = 3 elementos)
        int[] subArray = Arrays.copyOfRange(serie, 1, 4);
        System.out.println("copyOfRange [1, 4):   " + Arrays.toString(subArray)); 


        // --- EQUALS (Comparar contenido elemento a elemento) ---
        System.out.println("\n--- EQUALS ---");
        int[] x = {1, 2, 3};
        int[] y = {1, 2, 3};
        System.out.println("Arrays.equals(x, y):  " + Arrays.equals(x, y));
    }
}