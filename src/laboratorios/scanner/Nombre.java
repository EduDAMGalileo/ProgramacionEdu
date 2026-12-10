package laboratorios.scanner;

  import java.util.Scanner;
  
  public class Nombre {
  
      public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          System.out.print("Nombre: ");
          String nombre = sc.next();
          System.out.print("Edad: ");
          int edad = sc.nextInt();
          System.out.println(nombre + " tiene " + edad + " años.");
      }
  }
