package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

//clase que se encarga de llenar los combobox obteniendo los datos de la base de datos y guarda lo seleccionado en una tabla de la base de datos
public class PeliculaDAO {
	private Connection connection;

	public PeliculaDAO() {
		this.connection = Conexion.getConnection();
	}

	// estos métodos llaman al método mostrarDatos con la consulta SQL
	// correspondiente y el nombre de la columna que se desea mostrar en el combobox
	public void comboEstudio(JComboBox<String> cbEstudio) {
		mostrarDatos(cbEstudio, "SELECT nombre_estudio FROM estudio", "nombre_estudio");
	}

	public void comboGenero(JComboBox<String> cbGenero) {
		mostrarDatos(cbGenero, "SELECT nombre_genero FROM genero", "nombre_genero");
	}

	public void comboIdioma(JComboBox<String> cbIdioma) {
		mostrarDatos(cbIdioma, "SELECT nombre_idioma FROM idioma", "nombre_idioma");
	}

	public void comboClasificacion(JComboBox<String> cbCalificacion) {
		mostrarDatos(cbCalificacion, "SELECT tipo_clasif FROM clasificacion", "tipo_clasif");
	}

	// Este método ejecuta la consulta SQL proporcionada (cs) y llena el JComboBox
	// (cb) con los datos obtenidos de la columna especificada (columna)
	private void mostrarDatos(JComboBox<String> cb, String cs, String columna) {
		PreparedStatement ps = null;
		ResultSet res = null;

		try {
			// prepara y ejecuta la consulta
			ps = connection.prepareStatement(cs);
			// Itera sobre el ResultSet y añade cada valor de la columna especificada al
			// JComboBox
			res = ps.executeQuery();

			while (res.next()) {
				cb.addItem(res.getString(columna));

			}

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage());
			// Cierra el ResultSet y el PreparedStatement en el bloque finally para liberar
			// recursos
		} finally {
			try {
				if (res != null)
					res.close();
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	// inserta los datos de la película en la base de datos
	public void guardarDatos(PeliculaVO pelicula, JFrame parentWindow) {
		String query = "INSERT INTO pelicula (titulo, estudio_selec, genero_selec, idioma_selec, clasif_selec) VALUES (?, ?, ?, ?, ?)";
		// para preparar la consulta de inserción
		try (PreparedStatement ps = connection.prepareStatement(query, java.sql.Statement.RETURN_GENERATED_KEYS)) {
			// asigna los valores de los parametros a la consulta
			ps.setString(1, pelicula.getTitulo());
			ps.setString(2, pelicula.getEstudio());
			ps.setString(3, pelicula.getGenero());
			ps.setString(4, pelicula.getIdioma());
			ps.setString(5, pelicula.getClasif());
			// ejecuta la consulta y obtiene el número de filas insertadas
			int filasInsertadas = ps.executeUpdate();
			// si se insertaron filas, obtiene la clave generada (ID de la película) y la
			// imprime
			if (filasInsertadas > 0) {
				try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
					if (generatedKeys.next()) {
						int idPelicula = generatedKeys.getInt(1);
						JOptionPane.showMessageDialog(parentWindow, "ID de la película generada: " + idPelicula);
					}
				}
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

}
