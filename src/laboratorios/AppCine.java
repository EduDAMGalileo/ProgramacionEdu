package laboratorios;

public class AppCine {
    public static void main(String[] args) {
        int[] edades = {35, 8, 70, 15};
        double total = calcularTotal(edades);
        System.out.printf("Entradas: %d%n", edades.length);
        System.out.printf("Total: %.2f euros%n", total);
    }

    static double calcularTotal(int[] edades) {
        double total = 0;
        for (int i = 1; i < edades.length; i++) {
            total += precio(edades[i]);
        }
        return total;
    }

    static double precio(int edad) {
        if (edad < 12) {
            return 5.0;
        } else if (edad >= 65) {
            return 5.5;
        } else {
            return 8.0;
        }
    }
}
