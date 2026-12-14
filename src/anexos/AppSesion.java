package anexos;

public class AppSesion {
	public static void main(String[] args) {
		Sesion s = new Sesion("Dune", 3, 120);
		s.vender(4);
		s.vender(200);
		System.out.println("Butacas libres: " + s.getLibres());
	}
}
