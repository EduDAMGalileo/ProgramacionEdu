package anexos;

import java.util.Scanner;

public class DebugEscaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números? ");
        int n = sc.nextInt();
        int suma = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            suma += sc.nextInt();
        }
        System.out.println("Suma: " + suma);
        sc.close();
    }
}
