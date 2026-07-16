package aula_10.Desafio;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Desafio2 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Dado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Desafio2 frame = new Desafio2();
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
	public Desafio2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Introducao = new JLabel("Desafio 2 --- SENHA");
		Introducao.setBounds(157, 10, 149, 17);
		Introducao.setHorizontalAlignment(SwingConstants.CENTER);
		Introducao.setFont(new Font("Times New Roman", Font.BOLD, 14));
		contentPane.add(Introducao);
		
		JLabel Info = new JLabel("Insira sua senha:");
		Info.setBounds(83, 48, 89, 14);
		contentPane.add(Info);
		
		JLabel Status = new JLabel("Sua senha é:");
		Status.setBounds(121, 124, 77, 17);
		contentPane.add(Status);
		
		JLabel Resultado = new JLabel("");
		Resultado.setBounds(209, 119, 138, 26);
		contentPane.add(Resultado);
		
		Dado = new JTextField();
		Dado.setBounds(186, 42, 120, 26);
		contentPane.add(Dado);
		Dado.setColumns(10);
		
		JButton btnNewButton = new JButton("Confirmar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String dado = Dado.getText().trim();

				if (dado.isEmpty()) {
				    Resultado.setText("CAMPO VAZIO");
				} else if (dado.length() < 6 || dado.length() > 12) {
				    Resultado.setText("Limite ultrapassado");
				} else {

				    // Apenas números
				    if (dado.matches("\\d+")) {
				        Resultado.setText("SENHA FRACA");
				    }
				    // Apenas letras
				    else if (dado.matches("[a-zA-Z]+")) {
				        Resultado.setText("SENHA FRACA");
				    }
				    // Letras e números
				    else if (dado.matches("(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]+")) {
				        Resultado.setText("SENHA INTERMEDIÁRIA");
				    }
				    // Letras, números e caractere especial
				    else if (dado.matches("(?=.*[a-zA-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).+")) {
				        Resultado.setText("SENHA FORTE");
				    }
				    // Outros casos
				    else {
				        Resultado.setText("SENHA INVÁLIDA");
				    }
				}
				
			}
		});
		btnNewButton.setBounds(217, 79, 89, 23);
		contentPane.add(btnNewButton);

	}
}
