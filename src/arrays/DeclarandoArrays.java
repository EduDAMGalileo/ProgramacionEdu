package arrays;
import java.util.Scanner;

public class DeclarandoArrays {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. DECLARAR primero y CREAR (reservar memoria) después con 'new'
        // Los corchetes [] indican que es un array.
        int[] edades;          // Declaración (aún no tiene tamaño ni espacio en memoria)
        edades = new int[5];   // Inicialización: reservamos espacio para 5 enteros (del 0 al 4)
        // Por defecto, Java rellena los arrays de int con ceros: {0, 0, 0, 0, 0}

        // Nota: también es válido poner los corchetes después del nombre (int edades[];),
        // aunque por convención en Java se ponen junto al tipo de dato (int[] edades;).
        

        
        // 2. DECLARAR Y CREAR en una sola línea con 'new'
        double[] precios = new double[3]; // Por defecto vale: {0.0, 0.0, 0.0}
        String[] nombres = new String[4]; // Por defecto los objetos valen: {null, null, null, null}
        
        

        // 3. DECLARAR E INICIALIZAR con valores directos (sin usar 'new')
        // Java cuenta automáticamente cuántos elementos hay y fija el tamaño.
        String[] modulos = {"Programación", "Bases de Datos", "Sistemas", "Marcas"};
        

        // 4. TAMAÑO DINÁMICO: Declarar el array usando una variable pedida por teclado
        System.out.print("¿Cuántas notas quieres guardar?: ");
        int tamano = teclado.nextInt();
        

        // El tamaño de un array puede venir de una variable, pero una vez creado NO puede cambiar.
        double[] notas = new double[tamano];

        // 5. MOSTRAR LAS LONGITUDES (.length)
        // OJO: En los arrays 'length' es una propiedad (NO lleva paréntesis como en String.length()).
        System.out.println("\n--- LONGITUD DE LOS ARRAYS ---");
        System.out.println("Longitud de 'edades': " + edades.length);
        System.out.println("Longitud de 'precios': " + precios.length);
        System.out.println("Longitud de 'nombres': " + nombres.length);
        System.out.println("Longitud de 'modulos': " + modulos.length);
        System.out.println("Longitud de 'notas' (elegida por el usuario): " + notas.length);

        teclado.close();
    }
}