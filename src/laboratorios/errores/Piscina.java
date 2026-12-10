package laboratorios.errores;

import java.util.Scanner;

public class Piscina {
  
      public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          final double PRECIO = 4.50;
          
          sc.
  
          System.out.print("Edad: ");
          int edad = sc.nextInt();
          System.out.print("Numero de entradas: ");
          int entradas = sc.nextInt();
  
          String tipo ;
          if (edad < 14) {
              tipo = "infantil";
          } else if (edad >= 65) {
              tipo = "senior";
          } else {
        	  tipo = "general";
          }
 
          double total = entradas * PRECIO;
          if (tipo.equals("infantil") || tipo.equals("senior")) {
              total = total / 2;
          }
  
          System.out.println("Tarifa: " + tipo);
          System.out.printf("Total: %.2f euros%n", total);
      }
  }

