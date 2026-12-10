package arrays;

public class ArraysContadores {
    public static void main(String[] args) {

      
        int[] veces = new int[6]; 

        System.out.println("Lanzando el dado 6.000 veces...");

        for (int t = 0; t < 6000; t++) {
            int cara = (int) (Math.random() * 6) + 1; 
            veces[cara - 1]++; 
        }

        System.out.println("\n--- RESULTADOS ---");
        int total = 0;
        for (int i = 0; i < veces.length; i++) {
            System.out.printf("Cara %d: %d veces%n", i + 1, veces[i]);
            total += veces[i];
        }

        System.out.println("------------------");
        System.out.println("Total comprobado: " + total + " tiradas");
    }
}