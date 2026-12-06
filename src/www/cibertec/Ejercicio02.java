package www.cibertec;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

// Ejercicio 02 · Reto alumno · Caso Rosita: ¿cuántos cuadernos alcanzan?
// Doña Rosa vende cuadernos: Standford S/ 6.50 · Alpha S/ 5.00 · Justus S/ 4.50 · Loro S/ 3.50.
// Con el botón Alcanza:
//   - Mientras el siguiente cuaderno quepa en el presupuesto, súmalo.
//   - Muestra cuántos cuadernos alcanzan, el gasto y el vuelto (sin descuento).
// Usa un while con un contador y un acumulador, y el método obtenerPrecio (ya viene abajo).
// ¡Hazlo como la laptop de Cuybit!
// La ventana ya está armada: solo programa el botón Alcanza.
public class Ejercicio02 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblMarca;
	private JComboBox<String> cboMarca;
	private JLabel lblPresupuesto;
	private JTextField txtPresupuesto;
	private JButton btnAlcanza;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Ejercicio02 frame = new Ejercicio02();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public Ejercicio02() {
		setTitle("Caja Rosita");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblMarca = new JLabel("Marca");
		lblMarca.setBounds(10, 14, 80, 23);
		contentPane.add(lblMarca);

		cboMarca = new JComboBox<String>();
		cboMarca.setModel(new DefaultComboBoxModel<String>(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		cboMarca.setBounds(95, 14, 120, 23);
		contentPane.add(cboMarca);

		lblPresupuesto = new JLabel("Presupuesto");
		lblPresupuesto.setBounds(10, 44, 80, 23);
		contentPane.add(lblPresupuesto);

		txtPresupuesto = new JTextField();
		txtPresupuesto.setBounds(95, 44, 120, 23);
		contentPane.add(txtPresupuesto);
		txtPresupuesto.setColumns(10);

		btnAlcanza = new JButton("Alcanza");
		btnAlcanza.addActionListener(this);
		btnAlcanza.setBounds(270, 12, 120, 25);
		contentPane.add(btnAlcanza);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(270, 42, 120, 25);
		contentPane.add(btnBorrar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 80, 380, 200);
		contentPane.add(scrollPane);

		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		scrollPane.setViewportView(textArea);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAlcanza) {
			actionPerformedBtnAlcanza(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnAlcanza(ActionEvent e) {
		// Declaración de variables
		
		// Entrada de datos
		
		// Proceso de cálculo
		
		// Salida de resultados
		
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		cboMarca.setSelectedIndex(0);
		txtPresupuesto.setText("");
		textArea.setText("");
		txtPresupuesto.requestFocus();
	}

	// Método de la Semana 4 (ya hecho): úsalo en el botón Alcanza

	// Devuelve el precio de la marca: 0 Standford, 1 Alpha, 2 Justus, 3 Loro
	double obtenerPrecio(int marca) {
		switch (marca) {
		case 0:
			return 6.50;
		case 1:
			return 5.00;
		case 2:
			return 4.50;
		default:
			return 3.50;
		}
	}
}
