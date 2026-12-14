package anexos;

public class Sesion {
	private String pelicula;
	private int sala;
	private int libres;

	public Sesion(String pelicula, int sala, int aforo) {
		this.pelicula = pelicula;
		this.sala = sala;
		this.libres = aforo;
	}

	public boolean vender(int cuantas) {
		if (cuantas > libres) {
			return false;
		}
		libres -= cuantas;
		return true;
	}

	public String getPelicula() { return pelicula; }
	public int getSala() { return sala; }
	public int getLibres() { return libres; }
}
