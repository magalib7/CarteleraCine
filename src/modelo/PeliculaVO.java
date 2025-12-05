package modelo;

public class PeliculaVO {
	private String estudio;
	private String genero;
	private String idioma;
	private String clasif;

	public PeliculaVO(String titulo, String estudio, String genero, String idioma, String clasif) {
		this.titulo = titulo;
		this.estudio = estudio;
		this.genero = genero;
		this.idioma = idioma;
		this.clasif = clasif;
	}

	private String titulo;

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getEstudio() {
		return estudio;
	}

	public void setEstudio(String estudio) {
		this.estudio = estudio;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public String getClasif() {
		return clasif;
	}

	public void setClasif(String clasif) {
		this.clasif = clasif;
	}

}
