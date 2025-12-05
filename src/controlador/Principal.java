package controlador;

import modelo.MostrarReporte;
import vista.VentanaCartelera;
import vista.VentanaFuncion;
import vista.VentanaPelicula;
import vista.VentanaPrincipal;

public class Principal {
	// objeto de la clase coordinador que coordina todas las ventanas
	Coordinador miCoordinador;
	// objeto de las ventanas
	VentanaPrincipal miVentanaPrincipal;
	VentanaPelicula miVentanaPelicula;
	VentanaFuncion miVentanaFuncion;
	VentanaCartelera miVentanaCartelera;
	MostrarReporte miMostrarReporte;

	public static void main(String[] args) {
		// instancia de principal que llama al metodo iniciar
		Principal miPrincipal = new Principal();
		miPrincipal.iniciar();

	}

	private void iniciar() {
		// inicializa el coordinador y los objetos
		miCoordinador = new Coordinador();
		miVentanaPrincipal = new VentanaPrincipal();
		miVentanaPelicula = new VentanaPelicula();
		miVentanaFuncion = new VentanaFuncion();
		miVentanaCartelera = new VentanaCartelera();
		miMostrarReporte = new MostrarReporte();
		
		// se establecen las ventanas en el coordinador
		miCoordinador.setMiVentanaPrincipal(miVentanaPrincipal);
		miCoordinador.setMiVentanaPelicula(miVentanaPelicula);
		miCoordinador.setMiVentanaFuncion(miVentanaFuncion);
		miCoordinador.setMiVentanaCartelera(miVentanaCartelera);
		miCoordinador.setMiMostrarReporte(miMostrarReporte);
		
		// establece el coordinador en cada ventana
		miVentanaPrincipal.setMiCoordinador(miCoordinador);
		miVentanaPelicula.setMiCoordinador(miCoordinador);
		miVentanaFuncion.setMiCoordinador(miCoordinador);
		miVentanaCartelera.setMiCoordinador(miCoordinador);
		miMostrarReporte.setMiCoordinador(miCoordinador);
		
		// hace visible la ventana principal
		miVentanaPrincipal.setVisible(true);

	}

}
