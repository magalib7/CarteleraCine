package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CarteleraDAO {
	private Connection connection;

	public CarteleraDAO() {
		this.setConnection(Conexion.getConnection());
	}

	public Connection getConnection() {
		return connection;
	}

	public void setConnection(Connection connection) {
		this.connection = connection;
	}

	public List<CarteleraVO> obtenerCartelera() {
		List<CarteleraVO> listaCartelera = new ArrayList<>();

		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		try {

			String query = "SELECT id_funcion, id_pelicula, sala_selec, dia_selec, hora_selec FROM funcion";
			preparedStatement = connection.prepareStatement(query);
			resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				CarteleraVO cartelera = new CarteleraVO();
				cartelera.setIdFuncion(resultSet.getInt("id_funcion"));
				cartelera.setIdPelicula(resultSet.getInt("id_pelicula"));
				cartelera.setSala(resultSet.getString("sala_selec"));
				cartelera.setDia(resultSet.getString("dia_selec"));
				cartelera.setHora(resultSet.getString("hora_selec"));
				listaCartelera.add(cartelera);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Cerrar recursos
			try {
				if (resultSet != null)
					resultSet.close();
				if (preparedStatement != null)
					preparedStatement.close();

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return listaCartelera;
	}

}
