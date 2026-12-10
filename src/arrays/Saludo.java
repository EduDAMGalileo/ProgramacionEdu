package arrays;

public class Saludo {
    public static void main(String[] args) {

        System.out.println("Número de argumentos recibidos (args.length): " + args.length);
        if (args.length == 0) {
            System.out.println("No has indicado ningún nombre.");
        }

        for (String nombre : args) {
            System.out.println("Hola, " + nombre);
        }
    }
}