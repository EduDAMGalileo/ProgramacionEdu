package laboratorios.depurador;

  public class Extensiones {
  
      public static void main(String[] args) {
          System.out.println(extension("foto.jpg"));
          System.out.println(extension("datos.csv"));
          System.out.println(extension("web.html"));
          System.out.println(extension("notas.md"));
      }
  
      static String extension(String fichero) {
          int punto = fichero.lastIndexOf('.');
          int fin = punto + 4;
          return fichero.substring(punto + 1, fin);
      }
  }
