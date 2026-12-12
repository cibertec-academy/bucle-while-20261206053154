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

// Ejercicio 01 · La alcancía de Cuybit
// Cuybit mete S/ 10 cada día en su alcancía. Ingresa cuánto quiere juntar:
//   - Muestra cada día y lo que lleva juntado.
//   - Al final: ¿cuántos días fueron? (contador)
//   - ¿Cuánto dinero juntó? (acumulador)
// No sabemos cuántos días: repite con un while MIENTRAS no llegue a la meta.
// Prueba: meta 45 -> Días : 5 / Total juntado : 50
// La ventana ya está armada: solo programa el botón Procesar.
public class Ejercicio01 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblMeta;
	private JTextField txtMeta;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Ejercicio01 frame = new Ejercicio01();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public Ejercicio01() {
		setTitle("Alcancía");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblMeta = new JLabel("Meta");
		lblMeta.setBounds(10, 14, 80, 23);
		contentPane.add(lblMeta);

		txtMeta = new JTextField();
		txtMeta.setBounds(95, 14, 120, 23);
		contentPane.add(txtMeta);
		txtMeta.setColumns(10);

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
		txtMeta.setText("");
		textArea.setText("");
		txtMeta.requestFocus();
	}
}
