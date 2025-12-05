package vista;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.Coordinador;
import modelo.Conexion;

public class VentanaPrincipal extends JFrame {
	// objeto que coordina las interacciones entre las ventanas
	private Coordinador miCoordinador;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnPeli;
	private JButton btnFunc;
	private JButton btnCart;
	// objeto de conexion
	private Connection connection;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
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
	// contructor
	public VentanaPrincipal() {
		// establece la conexion a la base de datos
		connection = Conexion.getConnection();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 510, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		// boton pelicula
		btnPeli = new JButton("Pelicula");
		btnPeli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaPelicula();
			}
		});
		btnPeli.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnPeli.setBounds(88, 150, 89, 23);
		contentPane.add(btnPeli);

		// boton funcion
		btnFunc = new JButton("Funcion");
		btnFunc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaFuncion();
			}
		});
		btnFunc.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnFunc.setBounds(218, 150, 89, 23);
		contentPane.add(btnFunc);

		// boton cartelera
		btnCart = new JButton("Cartelera");
		btnCart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				miCoordinador.mostrarVentanaCartelera();
			}
		});
		btnCart.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnCart.setBounds(343, 150, 89, 23);
		contentPane.add(btnCart);

		// asegura que la conexion se cierre cuando se cierra la ventana principal
		addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent windowEvent) {
				Conexion.desconectar();
			}
		});
	}

	// setter y getter
	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}

	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}

	public JButton getBtnPeli() {
		return btnPeli;
	}

	public JButton getBtnFunc() {
		return btnFunc;
	}

	public JButton getBtnCart() {
		return btnCart;
	}
}
