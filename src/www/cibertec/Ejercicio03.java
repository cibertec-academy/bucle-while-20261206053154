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

// Ejercicio 03 · do-while · Los saltos de Cuybit
// Cuybit sale a saltar y cada salto avanza 2 metros. Ingresa cuántos saltos quiere dar:
//   - Imprime cada salto.
//   - Al final: ¿cuántos saltos dio? (contador)
//   - ¿Cuántos metros avanzó? (acumulador)
// Cuybit salta al menos una vez, aunque ingreses 0: usa do-while.
// Prueba: saltos 3 -> Saltos : 3 / Metros : 6
// La ventana ya está armada: solo programa el botón Procesar.
public class Ejercicio03 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblSaltos;
	private JTextField txtSaltos;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Ejercicio03 frame = new Ejercicio03();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public Ejercicio03() {
		setTitle("Saltos");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 420, 330);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblSaltos = new JLabel("Saltos");
		lblSaltos.setBounds(10, 14, 80, 23);
		contentPane.add(lblSaltos);

		txtSaltos = new JTextField();
		txtSaltos.setBounds(95, 14, 120, 23);
		contentPane.add(txtSaltos);
		txtSaltos.setColumns(10);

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
		txtSaltos.setText("");
		textArea.setText("");
		txtSaltos.requestFocus();
	}
}
