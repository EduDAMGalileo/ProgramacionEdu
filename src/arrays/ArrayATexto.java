package arrays;

import java.util.Arrays;

public class ArrayATexto {
    public static void main(String[] args) {

    	//OJO, código complicado!!
    	
        System.out.println("--- 14.1 PROCESAR LÍNEA TIPO CSV CON split ---");
        String linea = "Ana;22;Madrid";
        String[] campos = linea.split(";");

        System.out.println("Campos obtenidos: " + campos.length); 
        System.out.println("Nombre: " + campos[0]);               
        int edad = Integer.parseInt(campos[1]);                   
        System.out.println("Edad + 1: " + (edad + 1));            
        System.out.println("Ciudad: " + campos[2]);


        // --- LAS 4 SORPRESAS HABITUALES DE split() ---
        System.out.println("\n--- SORPRESAS DE split() ---");

        // 1. Separadores seguidos en medio dejan trozos vacíos ""
        String[] r1 = "Ana,Luis,,Marta".split(",");
        System.out.println("1) \"Ana,Luis,,Marta\".split(\",\") -> "
                + Arrays.toString(r1) + " (" + r1.length + " elementos)");

        // 2. Los trozos vacíos del FINAL se descartan automáticamente
        String[] r2 = "a,b,,".split(",");
        System.out.println("2) \"a,b,,\".split(\",\")           -> "
                + Arrays.toString(r2) + " (" + r2.length + " elementos)");

        // 3. Espacios al principio y repetidos crean trozos vacíos (el del final se descarta)
        String[] r3 = " hola   mundo ".split(" ");
        System.out.println("3) \" hola   mundo \".split(\" \")  -> "
                + Arrays.toString(r3) + " (" + r3.length + " elementos)");

        // 4. TRAMPA DEL PUNTO: el separador es una expresión regular (regex)
        // En regex, "." significa "cualquier carácter", así que todo es separador -> array vacío
        String[] r4 = "1.5.2".split(".");
        System.out.println("4) \"1.5.2\".split(\".\")           -> "
                + Arrays.toString(r4) + " (" + r4.length + " elementos)");


        System.out.println("\n--- RECETAS CON EXPRESIONES REGULARES ---");

        // Receta A: Para separar por punto literal (u otro símbolo especial como |), usa "\\."
        String[] version = "1.5.2".split("\\.");
        System.out.println("Con \"\\\\.\":           " + Arrays.toString(version)); // [1, 5, 2]

        // Receta B: Para separar por palabras limpiamente (quita espacios extremos y agrupa varios espacios)
        String[] palabras = " hola   mundo ".strip().split("\\s+");
        System.out.println("Con strip + \"\\\\s+\": " + Arrays.toString(palabras));


        // =========================================================================
        //DE ARRAY A TEXTO (String.join) Y CARACTERES (toCharArray)
        // =========================================================================
        System.out.println("\n--- 14.2. String.join() Y toCharArray() ---");

        // String.join es la operación inversa de split: une los trozos con un separador
        String[] partes = {"2026", "10", "09"};
        String fecha = String.join("-", partes);
        System.out.println("Fecha unida con join: " + fecha); // 2026-10-09

        // Truco para "modificar" un String (que es inmutable):
        //   1. Pasar a char[] (sí es mutable)
        //   2. Modificar / ordenar el char[]
        //   3. Volver a construir un String con new String(char[])
        char[] letras = "Java".toCharArray(); // ['J', 'a', 'v', 'a']
        Arrays.sort(letras);                  // ['J', 'a', 'a', 'v'] ('J' mayúscula va antes que 'a')
        String ordenada = new String(letras); // "Jaav"

        System.out.println("Array ordenado:       " + Arrays.toString(letras));
        System.out.println("Nuevo String:         " + ordenada);
    }
}