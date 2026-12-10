package laboratorios.bucles;

public class Tres {
	public static void main(String[] args) {
		System.out.println(sumaFor(0)); 
		System.out.println(sumaWhile(0));
		System.out.println(sumaDo(0));
		System.out.println(cifrasWhile(0));
		System.out.println(cifrasDo(0));
	}
	
	static int cifrasWhile(int numero) {
	    int cifras = 0;
	    while (numero != 0) {
	        numero = numero / 10;
	        cifras++;
	    }
	    return cifras;
	}

	static int cifrasDo(int numero) {
	    int cifras = 0;
	    do {
	        numero = numero / 10;
	        cifras++;
	    } while (numero != 0);
	    return cifras;
	}

	
	static int sumaFor(int n) {
	    int suma = 0;
	    for (int i = 1; i <= n; i++) {
	        suma = suma + i;
	    }
	    return suma;
	}

	static int sumaWhile(int n) {
	    int suma = 0;
	    int i = 1;
	    while (i <= n) {
	        suma = suma + i;
	        i++;
	    }
	    return suma;
	}

	static int sumaDo(int n) {
	    int suma = 0;
	    int i = 1;
	    do {
	        suma = suma + i;
	        i++;
	    } while (i <= n);
	    return suma;
	}


}
