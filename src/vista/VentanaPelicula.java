package vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;
import modelo.Conexion;
import modelo.MostrarReporte;
import modelo.PeliculaDAO;
import modelo.PeliculaVO;

public class VentanaPelicula extends JFrame {
	// objeto que coordina las interacciones entre las ventanas
	private Coordinador miCoordinador;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JComboBox<String> cb_estudio;
	private JButton btnCancelar;
	private JButton btnAtras;
	private JButton btnCargar;
	private JComboBox<String> cb_genero;
	private JComboBox<String> cb_idioma;
	private JComboBox<String> cb_clasif;
	private JTextField txtIngresaTit;
	// objeto de conexion
	private Connection connection;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPelicula frame = new VentanaPelicula();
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
	public VentanaPelicula() {
		// establece la conexion a la base de datos
		// Aunque la conexión es static en la clase Conexion, necesitamos acceder a ella
		// desde diferentes partes de la aplicación. Al llamar a
		// Conexion.getConnection(), obtenemos la conexión compartida que se creó en el
		// bloque estático de la clase Conexion.
		// Esto no crea una nueva conexión, sino que reutiliza la conexión existente. No
		// hay necesidad de pasar la conexión como parámetro
		setConnection(Conexion.getConnection());
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 675, 495);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);

		// BOTON GUARDAR DATOS
		btnCargar = new JButton("Cargar");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// codigo que se ejecuta cuando se presiona el boton
				// se crea una instancia de la clase llenarcombospelicula que contiene metodos
				// para interactuar con la base de datos
				PeliculaDAO carga = new PeliculaDAO();
				// obtiene lo seleccionado del combobox y textfield
				// convierte el objeto devuelto por getSelectedItem() a String. Necesario porque
				// getSelectedItem() devuelve un Object, y necesitamos un String para pasarlo al
				// método guardarDatos.
				String Estudio = (String) cb_estudio.getSelectedItem();
				String Genero = (String) cb_genero.getSelectedItem();
				String Idioma = (String) cb_idioma.getSelectedItem();
				String Clasif = (String) cb_clasif.getSelectedItem();
				String Titulo = txtIngresaTit.getText();

				PeliculaVO peliculaVO = new PeliculaVO(Titulo, Estudio, Genero, Idioma, Clasif);

				// Llamar al método para guardar los datos en la base de datos
				carga.guardarDatos(peliculaVO, VentanaPelicula.this);

			}
		});
		btnCargar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnCargar);

		btnAtras = new JButton("Atras");
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaPrincipal();
				dispose();
			}
		});
		btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnAtras);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnCancelar);
		
		JButton btnReporte = new JButton("Reporte");
		btnReporte.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MostrarReporte mostrar = new MostrarReporte();
				mostrar.reporte();
			}
		});
		btnReporte.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnReporte);
		
		JButton btnExportar = new JButton("ReportePDF");
		btnExportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MostrarReporte exp = new MostrarReporte();
				exp.exportar();
			}
		});
		btnExportar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnExportar);

		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(null);

		JLabel lbl_id_peli = new JLabel("Id Película:");
		lbl_id_peli.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_id_peli.setBounds(10, 28, 110, 30);
		panel_1.add(lbl_id_peli);

		JLabel lbl_est = new JLabel("Estudio:");
		lbl_est.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_est.setBounds(10, 148, 110, 30);
		panel_1.add(lbl_est);

		JLabel lbl_gen = new JLabel("Género:");
		lbl_gen.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_gen.setBounds(10, 213, 110, 30);
		panel_1.add(lbl_gen);

		JLabel lbl_idio = new JLabel("Idioma:");
		lbl_idio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_idio.setBounds(10, 283, 110, 30);
		panel_1.add(lbl_idio);

		JLabel lbl_clasi = new JLabel("Clasificación:");
		lbl_clasi.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_clasi.setBounds(10, 354, 110, 30);
		panel_1.add(lbl_clasi);

		JLabel lbl_ATMpelicula = new JLabel("");
		lbl_ATMpelicula.setBackground(new Color(128, 128, 255));
		lbl_ATMpelicula.setForeground(new Color(0, 0, 0));
		lbl_ATMpelicula.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_ATMpelicula.setBounds(178, 28, 110, 30);
		panel_1.add(lbl_ATMpelicula);

		// Crea un nuevo JComboBox vacío
		cb_estudio = new JComboBox<>();
		// crea una instancia de la clase llenarcombospeliculas
		PeliculaDAO llenarE = new PeliculaDAO();
		// Llama al método comboEstudio de LlenarCombosPelicula, que llena el JComboBox
		// con los estudios disponibles
		llenarE.comboEstudio(cb_estudio);
		cb_estudio.setBounds(178, 148, 442, 34);
		panel_1.add(cb_estudio);

		cb_genero = new JComboBox<>();
		PeliculaDAO llenarG = new PeliculaDAO();
		llenarG.comboGenero(cb_genero);
		cb_genero.setBounds(178, 213, 442, 34);
		panel_1.add(cb_genero);

		cb_idioma = new JComboBox<>();
		PeliculaDAO llenarI = new PeliculaDAO();
		llenarI.comboIdioma(cb_idioma);
		cb_idioma.setBounds(178, 283, 442, 34);
		panel_1.add(cb_idioma);

		cb_clasif = new JComboBox<>();
		PeliculaDAO llenarC = new PeliculaDAO();
		llenarC.comboClasificacion(cb_clasif);
		cb_clasif.setBounds(178, 354, 442, 34);
		panel_1.add(cb_clasif);

		JLabel lblTitulo = new JLabel("Título:");
		lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblTitulo.setBounds(10, 91, 110, 30);
		panel_1.add(lblTitulo);

		txtIngresaTit = new JTextField();
		txtIngresaTit.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtIngresaTit.setBounds(178, 90, 442, 34);
		panel_1.add(txtIngresaTit);
		txtIngresaTit.setColumns(10);

		JLabel lblNewLabel = new JLabel("Generado automaticamente al cargar los datos");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(178, 26, 442, 34);
		panel_1.add(lblNewLabel);
	}

	
	// setter y getter
	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}

	public JComboBox getCb_estudio() {
		return cb_estudio;
	}

	public JButton getBtnCancelar() {
		return btnCancelar;
	}

	public JButton getBtnAtras() {
		return btnAtras;
	}

	public JButton getBtnCargar() {
		return btnCargar;
	}

	public JComboBox getCb_genero() {
		return cb_genero;
	}

	public JComboBox getCb_idioma() {
		return cb_idioma;
	}

	public JComboBox getCb_clasif() {
		return cb_clasif;
	}

	public Connection getConnection() {
		return connection;
	}

	public void setConnection(Connection connection) {
		this.connection = connection;
	}
}
