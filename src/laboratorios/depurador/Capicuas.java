package laboratorios.depurador;

public class Capicuas {

	public static void main(String[] args) {
		int limite = 100;
		int cuantos = contarCapicuas(limite);
		System.out.println("Capicuas entre 1 y " + limite + ": " + cuantos);
	}

	static int contarCapicuas(int limite) {
		int cuantos = 0;
		for (int i = 1; i < limite; i++) {
			if (esCapicua(i)) {
				cuantos++;
			}
		}
		return cuantos;
	}

	static boolean esCapicua(int n) {
		return n == invertir(n);
	}

	static int invertir(int n) {
		int invertido = 0;
		while (n > 9) {
			invertido = invertido * 10 + n % 10;
			n = n / 10;
		}
		return invertido;
	}
}
