package aula_10.Desafio;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import aula_10.Tela1;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Desafio_alua1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNota1;
	private JTextField txtNota2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Desafio_alua1 frame = new Desafio_alua1();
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
	public Desafio_alua1() {
		setForeground(new Color(0, 128, 128));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setForeground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Sistema --- Alunos");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setBounds(154, 11, 134, 21);
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		contentPane.add(lblNewLabel);
		
		txtNota1 = new JTextField();
		txtNota1.setToolTipText("Digite sua nota...");
		txtNota1.setBounds(251, 67, 134, 30);
		contentPane.add(txtNota1);
		txtNota1.setColumns(10);
		
		JLabel lblNota = new JLabel("Insira sua primeira nota:");
		lblNota.setBounds(92, 75, 149, 14);
		contentPane.add(lblNota);
		
		JLabel lblInsiraSuaSegunda = new JLabel("Insira sua segunda nota:");
		lblInsiraSuaSegunda.setBounds(92, 116, 149, 14);
		contentPane.add(lblInsiraSuaSegunda);
		
		txtNota2 = new JTextField();
		txtNota2.setToolTipText("Digite sua nota...");
		txtNota2.setColumns(10);
		txtNota2.setBounds(251, 108, 134, 30);
		contentPane.add(txtNota2);
		
		JLabel lblNewLabel_1 = new JLabel("Gabriel -- Programação");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(154, 32, 134, 26);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblStatus = new JLabel("");
		lblStatus.setBounds(48, 167, 213, 37);
		contentPane.add(lblStatus);
		
		JButton btnNewButton = new JButton("Calcular média");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String dado1 = txtNota1.getText().trim().replace(",", ".");
				String dado2 = txtNota2.getText().trim().replace(",", ".");
				
				if(!dado1.isEmpty() && !dado2.isEmpty()) {
					
					double nota1 = Double.parseDouble(dado1);
					double nota2 = Double.parseDouble(dado2);
					
					if (nota1 < 0 || nota2 < 0 || nota1 > 10 || nota2 >10) {
						JOptionPane.showMessageDialog(null, "Valor inválido");
						
					}else {
						
					
					double media = (nota1 + nota2) / 2;
					
					if (media > 10 || media < 0) {
						JOptionPane.showMessageDialog(null, "Valor inválido");
					}else {
						if(media < 5) {
							lblStatus.setText("Sua média é: " + media + " -- REPROVADO");
							
						}else if(media >= 5 && media < 7) {
							lblStatus.setText("Sua média é: " + media + " -- RECUPERAÇÃO");
							
						}else{
							lblStatus.setText("Sua média é: " + media + " -- APROVADO");
							
						}
					}
					}
					
				}else {
					JOptionPane.showMessageDialog(null,"Campo vazio");
				}
				
			}
		});
		btnNewButton.setBounds(251, 149, 134, 23);
		contentPane.add(btnNewButton);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int limpar = JOptionPane.showConfirmDialog(btnLimpar, 
						"Deseja limpar?",
						"Limpar o texto",
						JOptionPane.YES_NO_OPTION);
				if (limpar == JOptionPane.YES_OPTION) {
					txtNota1.setText("");
					
				}
			}
		});
		btnLimpar.setBounds(199, 227, 89, 23);
		contentPane.add(btnLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int sair = JOptionPane.showConfirmDialog(Desafio_alua1.this,
						"Deseja realmente sair?",
						"Confirmar saída",
						JOptionPane.YES_NO_OPTION);
				
				if (sair == JOptionPane.YES_OPTION) {
					System.exit(0);
					
				}
			}
		});
		btnSair.setBounds(335, 227, 89, 23);
		contentPane.add(btnSair);
		
		JLabel lblSuaMedia = new JLabel("SUA MÉDIA É:");
		lblSuaMedia.setBounds(92, 141, 89, 27);
		contentPane.add(lblSuaMedia);
		

	}
}
