package aula_10.Desafio;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Desafio3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField LoginDigitado;
	private JTextField SenhaDigitada;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Desafio3 frame = new Desafio3();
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
	public Desafio3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Introducao = new JLabel("Desafio 3 --- LOGIN");
		Introducao.setBounds(157, 10, 149, 17);
		Introducao.setHorizontalAlignment(SwingConstants.CENTER);
		Introducao.setFont(new Font("Times New Roman", Font.BOLD, 14));
		contentPane.add(Introducao);
		
		JLabel Login = new JLabel("Login:");
		Login.setBounds(157, 53, 46, 14);
		contentPane.add(Login);
		
		JLabel Senha = new JLabel("Senha:");
		Senha.setBounds(157, 119, 46, 14);
		contentPane.add(Senha);
		
		LoginDigitado = new JTextField();
		LoginDigitado.setBounds(157, 66, 149, 20);
		contentPane.add(LoginDigitado);
		LoginDigitado.setColumns(10);
		
		SenhaDigitada = new JTextField();
		SenhaDigitada.setColumns(10);
		SenhaDigitada.setBounds(157, 131, 149, 20);
		contentPane.add(SenhaDigitada);
		
		JLabel ErroLogin = new JLabel("");
		ErroLogin.setBounds(157, 94, 149, 14);
		contentPane.add(ErroLogin);
		
		JLabel ErroSenha = new JLabel("");
		ErroSenha.setBounds(157, 156, 149, 14);
		contentPane.add(ErroSenha);
		
		JButton btnNewButton = new JButton("Logar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String dadoLogin = LoginDigitado.getText().trim();
				String dadoSenha = SenhaDigitada.getText().trim();
				
				ErroLogin.setText("");
				ErroSenha.setText("");
				
				if (!dadoLogin.isEmpty() && !dadoSenha.isEmpty()) {
					if (dadoLogin.contains("@")) {
						if(dadoSenha.equals("admin")) {
							JOptionPane.showMessageDialog(null, "Bem vindo(a) -- Administrador(a)");
						
					} else {
						ErroSenha.setText("Senha errada");
					}
					}else if(dadoLogin.matches("\\d+")) {
						if (dadoSenha.equals("novato")) {
							JOptionPane.showMessageDialog(null, "Bem - vindo(a)");
						
					} else {
						ErroSenha.setText("Senha errada");
					}
						
					}else {
						ErroLogin.setText("Login não indentificado");
						
					}
					
				}else {
					ErroLogin.setText("Campo do Login vazio");
					ErroSenha.setText("Campo da senha vazia");
					return;
					
				}
				
				
			}
		});
		btnNewButton.setBounds(217, 181, 89, 23);
		contentPane.add(btnNewButton);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnSair.setBounds(335, 227, 89, 23);
		contentPane.add(btnSair);
		

	}
}
