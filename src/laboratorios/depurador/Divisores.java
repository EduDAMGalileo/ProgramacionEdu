package laboratorios.depurador;

public class Divisores {

	public static void main(String[] args) {
		int n = 12;
		System.out.println("Contando los divisores de " + n + "...");
		int cuantos = contarDivisores(n);
		System.out.println(n + " tiene " + cuantos + " divisores");
	}

	static int contarDivisores(int n) {
		int cuantos = 0;
		int divisor = 1;
		while (divisor <= n) {
			if (n % divisor == 0) {
				cuantos++;
				divisor++;
			}
		}
		return cuantos;
	}
}
