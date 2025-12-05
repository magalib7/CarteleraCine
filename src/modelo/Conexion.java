package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class Conexion {
	// Objeto que representa la conexión a la base de datos
	// al ser static, hay una única conexión compartida a la base de datos para toda
	// la aplicación
	private static Connection connection;
	private static String url = "jdbc:mysql://localhost:3306/complejo";
	private static String user = "root";
	private static String password = "admin";

	static {
		try {
			// intenta establecer una conexión a la base de datos usando la URL, el usuario
			// y la contraseña proporcionados.
			connection = DriverManager.getConnection(url, user, password);
			// si la conexión es exitosa, muestra un mensaje de éxito
			if (connection != null) {
				JOptionPane.showMessageDialog(null, "Conexión exitosa a la base de datos.");
			}
		} catch (SQLException e) { // si ocurre un error al intentar conectar, muestra un mensaje de error con los
									// detalles de la excepción.
			JOptionPane.showMessageDialog(null, "Error al conectar a la base de datos: " + e.getMessage());
		}
	}

	// método estático que devuelve la conexión a la base de datos. Permite a otras
	// clases obtener la conexión para realizar operaciones en la base de datos
	public static Connection getConnection() {
		return connection;
	}

	// método estático que cierra la conexión a la base de datos si está abierta
	// al ser static, puede ser llamado desde cualquier parte del programa para
	// asegurar que la conexión se cierre correctamente cuando ya no se necesite
	public static void desconectar() {
		if (connection != null) {
			try {
				connection.close();
				connection = null;
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
