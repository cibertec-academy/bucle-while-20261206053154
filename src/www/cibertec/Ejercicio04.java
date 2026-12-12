package www.cibertec;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

// Ejercicio 04 · Reto alumno · do-while · Las vueltas de Martha
// Martha sale a caminar y cada vuelta avanza 400 metros. Ingresa cuántos metros quiere caminar:
//   - Imprime cada vuelta.
//   - Al final: ¿cuántas vueltas dio? (contador)
//   - ¿Cuántos metros avanzó? (acumulador)
// Martha camina al menos una vuelta, aunque ingreses 0: usa do-while.
// Prueba: metros 1000 -> Vueltas : 3 / Metros : 1200
// La ventana ya está armada: solo programa el botón Procesar.
public class Ejercicio04 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblMetros;
	private JTextField txtMetros;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Ejercicio04 frame = new Ejercicio04();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public Ejercicio04() {
		setTitle("Vueltas");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblMetros = new JLabel("Metros");
		lblMetros.setBounds(10, 14, 80, 23);
		contentPane.add(lblMetros);

		txtMetros = new JTextField();
		txtMetros.setBounds(95, 14, 120, 23);
		contentPane.add(txtMetros);
		txtMetros.setColumns(10);

		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(270, 12, 120, 25);
		contentPane.add(btnProcesar);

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
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	protected void actionPerformedBtnProcesar(ActionEvent e) {
		// Declaración de variables

		// Entrada de datos

		// Proceso de cálculo

		// Salida de resultados

	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		txtMetros.setText("");
		textArea.setText("");
		txtMetros.requestFocus();
	}
}
