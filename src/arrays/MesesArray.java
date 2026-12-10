package arrays;

import java.util.Scanner;

public class MesesArray {

    static final int[] DIAS_MES = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    static final String[] NOMBRES_MES = {
        "enero", "febrero", "marzo", "abril",
        "mayo", "junio", "julio", "agosto",
        "septiembre", "octubre", "noviembre", "diciembre"
    };

    static int diasDelMes(int mes) {
        return DIAS_MES[mes - 1];
    }

    public static void main(String[] args) {

        System.out.println("--- CONSULTA DIRECTA ---");
        System.out.println(NOMBRES_MES[2] + ": " + diasDelMes(3));

        System.out.println("--- CONSULTA POR TECLADO ---");
        Scanner sc = new Scanner(System.in);
        System.out.print("\nIntroduce un número de mes (1-12): ");
        int mes = sc.nextInt();

        // Validamos antes de restar 1 para no provocar ArrayIndexOutOfBoundsException
        if (mes >= 1 && mes <= 12) {
            System.out.println("El mes de " + NOMBRES_MES[mes - 1]
                    + " tiene " + diasDelMes(mes) + " días.");
        } else {
            System.out.println("Error: el mes debe estar entre 1 y 12.");
        }

        System.out.println("\n--- RESUMEN DEL AÑO (ARRAYS PARALELOS)---");
        for (int i = 0; i < NOMBRES_MES.length; i++) {
            System.out.printf("Mes %2d (%-10s): %d días%n", i + 1, NOMBRES_MES[i], DIAS_MES[i]);
        }

        sc.close();
    }
}