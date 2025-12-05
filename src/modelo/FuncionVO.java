package modelo;

public class FuncionVO {
	private String idPelicula;
	private String sala;
	private String dia;
	private String hora;

	// Constructor
	public FuncionVO(String idPelicula, String sala, String dia, String hora) {
		this.idPelicula = idPelicula;
		this.sala = sala;
		this.dia = dia;
		this.hora = hora;
	}

	// Getters y Setters
	public String getIdPelicula() {
		return idPelicula;
	}

	public void setIdPelicula(String idPelicula) {
		this.idPelicula = idPelicula;
	}

	public String getSala() {
		return sala;
	}

	public void setSala(String sala) {
		this.sala = sala;
	}

	public String getDia() {
		return dia;
	}

	public void setDia(String dia) {
		this.dia = dia;
	}

	public String getHora() {
		return hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}
}
