package aula_10.WindowsBuilder;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Insets;
import java.awt.SystemColor;

public class Tela1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField TxtProduto;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela1 frame = new Tela1();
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
	public Tela1() {
		setResizable(false);
		setFont(new Font("Times New Roman", Font.ITALIC, 12));
		setTitle("Painel Teste - Gabriel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500);
		contentPane = new JPanel();
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setForeground(Color.GRAY);
		contentPane.setBorder(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);
		
		JLabel lblNewLabel = new JLabel("Painel de controle");
		lblNewLabel.setForeground(new Color(0, 128, 128));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 28));
		lblNewLabel.setBounds(286, 36, 211, 39);
		contentPane.add(lblNewLabel);
		
		TxtProduto = new JTextField();
		TxtProduto.setToolTipText("Digite aqui...");
		TxtProduto.setMargin(new Insets(2, 10, 2, 10));
		TxtProduto.setBounds(286, 105, 211, 31);
		contentPane.add(TxtProduto);
		TxtProduto.setColumns(10);
		
		JLabel IblProduto = new JLabel("Produto");
		IblProduto.setFont(new Font("Lucida Fax", Font.PLAIN, 14));
		IblProduto.setHorizontalAlignment(SwingConstants.LEFT);
		IblProduto.setBounds(286, 85, 66, 20);
		contentPane.add(IblProduto);
		
		JButton btRegistrar = new JButton("Registrar");
		btRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String produto = TxtProduto.getText().trim();
				
				if(!produto.isEmpty()) {
					JOptionPane.showMessageDialog(null,"" 
							+ "Nome do produto:\n"
							+ produto);
					TxtProduto.setText("");
					TxtProduto.requestFocus();
					
				}else {
					
					JOptionPane.showMessageDialog(null,"Campo vazio" + "Fazer");
				}
				
				
			}
		});
		btRegistrar.setBounds(286, 147, 89, 23);
		contentPane.add(btRegistrar);
		
		JButton btLimpar = new JButton("Limpar");
		btLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int limparProduto = JOptionPane.showConfirmDialog(Tela1.this,
						"Deseja realmente limpar?",
						"Confirmar saída",
						JOptionPane.YES_NO_OPTION);
				if (limparProduto == JOptionPane.YES_NO_OPTION) {
					TxtProduto.setText("");
					
				}
				
			}
		});
		btLimpar.setBounds(408, 147, 89, 23);
		contentPane.add(btLimpar);
		
		JButton btSair = new JButton("Sair");
		btSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int sair = JOptionPane.showConfirmDialog(Tela1.this,
						"Deseja realmente sair?",
						"Confirmar saída",
						JOptionPane.YES_NO_OPTION);
				
				if (sair == JOptionPane.YES_NO_OPTION) {
					System.exit(0);
					
				}
			}
		});
		btSair.setBounds(347, 181, 89, 23);
		contentPane.add(btSair);

	}
}
