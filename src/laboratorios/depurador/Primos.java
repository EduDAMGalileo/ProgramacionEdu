package laboratorios.depurador;

public class Primos {
  
      public static void main(String[] args) {
          System.out.println("2 -> " + esPrimo(2));
          System.out.println("7 -> " + esPrimo(7));
          System.out.println("10 -> " + esPrimo(10));
          System.out.println("13 -> " + esPrimo(13));
          System.out.println("21 -> " + esPrimo(21));
      }
  
      static boolean esPrimo(int n) {
          if (n < 2) {
              return false;
          }
          for (int divisor = 2; divisor < n; divisor++) {
              if (n % divisor == 0) {
                  return false;
              } else {
                  return true;
              }
          }
          return true;
      }
  }
