package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class FuncionDAO {
	private Connection connection;

	public FuncionDAO() {
		this.setConnection(Conexion.getConnection());
	}

	public void comboId_pelicula(JComboBox<String> cbId_pelicula) {
		mostrarDatosF(cbId_pelicula, "SELECT id_pelicula FROM pelicula", "id_pelicula");
	}

	public void comboSala(JComboBox<String> cbSala) {
		mostrarDatosF(cbSala, "SELECT numytipo_sala FROM sala", "numytipo_sala");
	}

	public void comboDia(JComboBox<String> cbDia) {
		mostrarDatosF(cbDia, "SELECT dia FROM dia", "dia");
	}

	public void comboHora(JComboBox<String> cbHora) {
		mostrarDatosF(cbHora, "SELECT hora FROM horario", "hora");
	}

	private void mostrarDatosF(JComboBox<String> cb, String cs, String columna) {
		// TODO Auto-generated method stub
		/* Connection con = null; */
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			/*
			 * con = Conexion.getConnection(); if (con != null) {
			 */
			ps = connection.prepareStatement(cs);
			rs = ps.executeQuery();

			while (rs.next()) {
				cb.addItem(rs.getString(columna));
			}
			/*
			 * }else { JOptionPane.showMessageDialog(null,
			 * "No se pudo establecer la conexión."); }
			 */
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage());
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public void guardarDatosF(FuncionVO funcion, JFrame parentWindow) {
		String query = "INSERT INTO funcion (id_pelicula, sala_selec, dia_selec, hora_selec) VALUES (?, ?, ?, ?)";

		try (/* Connection con = Conexion.getConnection(); */
				PreparedStatement ps = connection.prepareStatement(query, java.sql.Statement.RETURN_GENERATED_KEYS)) {

			ps.setString(1, funcion.getIdPelicula());
			ps.setString(2, funcion.getSala());
			ps.setString(3, funcion.getDia());
			ps.setString(4, funcion.getHora());

			int filasInsertadas = ps.executeUpdate();

			if (filasInsertadas > 0) {
				try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
					if (generatedKeys.next()) {
						int idFuncion = generatedKeys.getInt(1);
						JOptionPane.showMessageDialog(parentWindow, "ID de la funcion generada: " + idFuncion);
					}
				}
			}

		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}

	public List<String> obtenerIdsPeliculas() {
		List<String> idsPeliculas = new ArrayList<>();
		String query = "SELECT id_pelicula FROM pelicula";
		try (PreparedStatement ps = connection.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				idsPeliculas.add(rs.getString("id_pelicula"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return idsPeliculas;
	}

	public Connection getConnection() {
		return connection;
	}

	public void setConnection(Connection connection) {
		this.connection = connection;
	}

}
