package laboratorios.errores;

public class Reparto {
	public static void main(String[] args) {
		int caramelos = 20;
		int ninos = 0;
		double mediaDecimal = 20.0 / ninos;
		System.out.println("Con decimales: " + mediaDecimal);
		int porNino = caramelos / ninos;
		System.out.println("Por nino: " + porNino);
	}
}

