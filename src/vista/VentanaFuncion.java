package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;
import modelo.Conexion;
import modelo.FuncionDAO;
import modelo.FuncionVO;

public class VentanaFuncion extends JFrame {
	private Coordinador miCoordinador;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JComboBox<String> cb_idPelicula;
	private JComboBox<String> cb_sala;
	private JComboBox<String> cb_dia;
	private JComboBox<String> cb_hora;
	private JButton btnCancelar;
	private JButton btnCargar;
	private JButton btnVer;
	private Connection connection;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaFuncion frame = new VentanaFuncion();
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
	public VentanaFuncion() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 675, 495);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);

		connection = Conexion.getConnection();

		btnCargar = new JButton("Cargar");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FuncionDAO carga = new FuncionDAO();
				String IdPelicula = (String) cb_idPelicula.getSelectedItem();
				String Sala = (String) cb_sala.getSelectedItem();
				String Dia = (String) cb_dia.getSelectedItem();
				String Hora = (String) cb_hora.getSelectedItem();

				FuncionVO funcionVO = new FuncionVO(IdPelicula, Sala, Dia, Hora);

				// Llamar al método para guardar los datos en la base de datos
				carga.guardarDatosF(funcionVO, VentanaFuncion.this);

			}
		});
		btnCargar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnCargar);

		btnVer = new JButton("Ver");
		btnVer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaCartelera();
			}
		});
		btnVer.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.add(btnVer);

		JButton btnAtras = new JButton("Atras");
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

		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(null);

		JLabel lbl_id_estudio = new JLabel("Id Estudio:");
		lbl_id_estudio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_id_estudio.setBounds(10, 33, 110, 30);
		panel_1.add(lbl_id_estudio);

		JLabel lbl_fkidpeli = new JLabel("Id Película");
		lbl_fkidpeli.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_fkidpeli.setBounds(10, 102, 110, 30);
		panel_1.add(lbl_fkidpeli);

		JLabel lbl_sala = new JLabel("N° y tipo de sala");
		lbl_sala.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_sala.setBounds(10, 181, 134, 32);
		panel_1.add(lbl_sala);

		JLabel lbl_dia = new JLabel("Día");
		lbl_dia.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_dia.setBounds(10, 265, 110, 30);
		panel_1.add(lbl_dia);

		JLabel lbl_ATMestudio = new JLabel("Generado automaticamente al cargar los datos");
		lbl_ATMestudio.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_ATMestudio.setBounds(178, 33, 442, 30);
		panel_1.add(lbl_ATMestudio);

		cb_idPelicula = new JComboBox<>();
		FuncionDAO llenarIdP = new FuncionDAO();
		llenarIdP.comboId_pelicula(cb_idPelicula);
		cb_idPelicula.setBounds(178, 102, 442, 34);
		panel_1.add(cb_idPelicula);

		cb_sala = new JComboBox<>();
		FuncionDAO llenarS = new FuncionDAO();
		llenarS.comboSala(cb_sala);
		cb_sala.setBounds(178, 182, 442, 34);
		panel_1.add(cb_sala);

		cb_dia = new JComboBox<>();
		FuncionDAO llenarD = new FuncionDAO();
		llenarD.comboDia(cb_dia);
		cb_dia.setBounds(178, 263, 442, 34);
		panel_1.add(cb_dia);

		JLabel lbl_hora = new JLabel("Horario");
		lbl_hora.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_hora.setBounds(10, 342, 110, 30);
		panel_1.add(lbl_hora);

		cb_hora = new JComboBox<>();
		FuncionDAO llenarH = new FuncionDAO();
		llenarH.comboHora(cb_hora);
		cb_hora.setBounds(178, 342, 442, 34);
		panel_1.add(cb_hora);
		// listener para recargar el comb box al mostrar la ventana, cada vez que la
		// ventana se abra va a mostrar la informacion mas actualizada que haya en ese
		// momento
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				recargarComboIdPelicula();
			}
		});
	}

	// metodo para recargar el combo box de id_pelicula
	protected void recargarComboIdPelicula() {
		// TODO Auto-generated method stub
		FuncionDAO funcionDAO = new FuncionDAO();
		// cb_idPelicula.removeAllItems(); // Limpiar el combo box
		List<String> peliculas = funcionDAO.obtenerIdsPeliculas(); // Método que obtiene los IDs de las películas
		for (String idPelicula : peliculas) {
			cb_idPelicula.addItem(idPelicula);
		}

	}

	// setter y getter
	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}

	public JComboBox getCb_idPelicula() {
		return cb_idPelicula;
	}

	public JComboBox getCb_sala() {
		return cb_sala;
	}

	public JComboBox getCb_dia() {
		return cb_dia;
	}

	public JComboBox getCb_hora() {
		return cb_hora;
	}

	public JButton getBtnCancelar() {
		return btnCancelar;
	}

	public JButton getBtnCargar() {
		return btnCargar;
	}

	public JButton getBtnVer() {
		return btnVer;
	}
}
