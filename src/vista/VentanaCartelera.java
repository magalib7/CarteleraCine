package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import controlador.Coordinador;
import modelo.CarteleraDAO;
import modelo.CarteleraVO;
import modelo.Conexion;

public class VentanaCartelera extends JFrame {
	private Coordinador miCoordinador;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnEliminar;
	private JButton btnFuncionC;
	private JButton btnCancelar;
	private JButton btnVPrincipal;
	private JScrollPane scrollPane;
	private JTable tablaCartelera;
	private JButton deleteButton;
	private Connection connection;
	private JScrollPane scrollPane_1;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaCartelera frame = new VentanaCartelera();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaCartelera() {
		connection = Conexion.getConnection();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 675, 495);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);

		btnFuncionC = new JButton("Funcion");
		btnFuncionC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaFuncion();
				dispose();

			}
		});
		btnFuncionC.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnFuncionC);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eliminarFuncion();

			}
		});

		btnVPrincipal = new JButton("Principal");
		btnVPrincipal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaPrincipal();
				dispose();
			}
		});
		btnVPrincipal.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnVPrincipal);
		btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnEliminar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnCancelar);

		scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);

		tablaCartelera = new JTable();
		tablaCartelera.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "id_funcion", "id_pelicula", "sala_selec", "dia_selec", "hora_selec" }));

		scrollPane.setViewportView(tablaCartelera);

		// Cargar datos desde la base de datos
		cargarDatosCartelera();
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				cargarDatosCartelera();
			}
		});
	}

	private void eliminarFuncion() {
		PreparedStatement pst = null;

		try {

			// Verifica si hay una fila seleccionada
			int filaSeleccionada = tablaCartelera.getSelectedRow();
			if (filaSeleccionada == -1) {
				JOptionPane.showMessageDialog(null, "Por favor, seleccione una fila para eliminar.");
				return;
			}

			// Obtiene el id de la fila seleccionada
			int idFuncion = (int) tablaCartelera.getValueAt(filaSeleccionada, 0);

			// Construye la consulta SQL usando PreparedStatement para evitar inyecciones
			// SQL
			String sql = "DELETE FROM funcion WHERE id_funcion = ?";
			pst = connection.prepareStatement(sql);
			pst.setInt(1, idFuncion);

			// Ejecuta la actualización
			int n = pst.executeUpdate();

			// Verifica el resultado
			if (n > 0) {
				JOptionPane.showMessageDialog(null, "Función eliminada exitosamente.");
				// actualiza la tabla después de la eliminación si es necesario
				// Por ejemplo, recargar los datos en la tabla
				cargarDatosCartelera(); // método para actualizar la tabla
			} else {
				JOptionPane.showMessageDialog(null, "No se encontró la función para eliminar.");
			}

		} catch (SQLException e2) {
			// Muestra el error en un mensaje emergente
			JOptionPane.showMessageDialog(null, "Error al eliminar la función: " + e2.getMessage());
			e2.printStackTrace(); // Imprime la traza del error en la consola para más detalles
		} finally {
			// Cierra los recursos
			try {
				if (pst != null)
					pst.close();

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	private void cargarDatosCartelera() {
		CarteleraDAO carteleraDAO = new CarteleraDAO();
		List<CarteleraVO> carteleraList = carteleraDAO.obtenerCartelera();

		DefaultTableModel model = (DefaultTableModel) tablaCartelera.getModel();
		model.setRowCount(0); // Limpia la tabla antes de cargar nuevos datos

		for (CarteleraVO cartelera : carteleraList) {
			Object[] fila = new Object[] { cartelera.getIdFuncion(), cartelera.getIdPelicula(), cartelera.getSala(),
					cartelera.getDia(), cartelera.getHora() };
			model.addRow(fila);
		}
	}

	// setter y getter
	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}

	public JButton getBtnEliminar() {
		return btnEliminar;
	}

	public JButton getBtnAceptar() {
		return btnFuncionC;
	}

	public JButton getBtnVPrincipal() {
		return btnVPrincipal;
	}

	public JButton getBtnCancelar() {
		return btnCancelar;
	}
}
