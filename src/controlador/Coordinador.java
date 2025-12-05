package controlador;

import modelo.MostrarReporte;
import vista.VentanaCartelera;
import vista.VentanaFuncion;
import vista.VentanaPelicula;
import vista.VentanaPrincipal;

public class Coordinador {
	// objetos de cada ventana
	private VentanaPrincipal miVentanaPrincipal;
	private VentanaPelicula miVentanaPelicula;
	private VentanaFuncion miVentanaFuncion;
	private VentanaCartelera miVentanaCartelera;
	private MostrarReporte miMostrarReporte;

	// setters y getters
	public VentanaPrincipal getMiVentanaPrincipal() {
		return miVentanaPrincipal;
	}

	public void setMiVentanaPrincipal(VentanaPrincipal miVentanaPrincipal) {
		this.miVentanaPrincipal = miVentanaPrincipal;
	}

	public VentanaPelicula getMiVentanaPelicula() {
		return miVentanaPelicula;
	}

	public void setMiVentanaPelicula(VentanaPelicula miVentanaPelicula) {
		this.miVentanaPelicula = miVentanaPelicula;
	}

	public VentanaFuncion getMiVentanaFuncion() {
		return miVentanaFuncion;
	}

	public void setMiVentanaFuncion(VentanaFuncion miVentanaFuncion) {
		this.miVentanaFuncion = miVentanaFuncion;
	}

	public VentanaCartelera getMiVentanaCartelera() {
		return miVentanaCartelera;
	}

	public void setMiVentanaCartelera(VentanaCartelera miVentanaCartelera) {
		this.miVentanaCartelera = miVentanaCartelera;
	}

	// mostrar las ventanas
	public void mostrarVentanaPelicula() {
		miVentanaPelicula.setVisible(true);

	}

	public void mostrarVentanaFuncion() {
		miVentanaFuncion.setVisible(true);

	}

	public void mostrarVentanaCartelera() {
		miVentanaCartelera.setVisible(true);

	}

	public void mostrarVentanaPrincipal() {
		miVentanaPrincipal.setVisible(true);

	}

	public MostrarReporte getMiMostrarReporte() {
		return miMostrarReporte;
	}

	public void setMiMostrarReporte(MostrarReporte miMostrarReporte) {
		this.miMostrarReporte = miMostrarReporte;
	}

}
