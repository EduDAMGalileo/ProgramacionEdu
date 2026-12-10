package arrays;

public class ArraysParalelos {
    public static void main(String[] args) {

        String[] nombres = {"Ana", "Carlos", "Beatriz", "David", "Elena"};
        double[] notas   = {8.5,   4.0,      7.5,       9.0,     5.5};
        int[] edades     = {22,    21,       23,        20,      22};


        System.out.println("--- LISTADO DE LA CLASE ---");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%d. %-8s | %d años | Nota: %.1f%n",
                    i + 1, nombres[i], edades[i], notas[i]);
        }

        int mejor = 0;
        for (int i = 1; i < notas.length; i++) { 
            if (notas[i] > notas[mejor]) {
                mejor = i; 
            }
        }

        System.out.println("\n--- ALUMNO CON MEJOR NOTA ---");
        System.out.printf("Mejor nota: %s (%d años) con %.1f%n",
                nombres[mejor], edades[mejor], notas[mejor]);
    }
}