package aula_11.SegundoDia;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import aula_10.Desafio.Desafio_alua1;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import java.awt.Canvas;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;

public class Projeto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea Resultado;
	private JTextField ProdutoDigitado;
	private JTextField ValorDigitado;
	private JTextField QuantidadeDigitado;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Projeto frame = new Projeto();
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
	public Projeto() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel TelaCadastroSimples = new JLabel("Cadastro Simples de Produto");
		TelaCadastroSimples.setFont(new Font("Arial", Font.BOLD, 22));
		TelaCadastroSimples.setHorizontalAlignment(SwingConstants.CENTER);
		TelaCadastroSimples.setBounds(17, 25, 400, 30);
		contentPane.add(TelaCadastroSimples);
		
		JLabel Produto = new JLabel("Produto:");
		Produto.setBounds(46, 69, 52, 14);
		contentPane.add(Produto);
		
		ProdutoDigitado = new JTextField();
		ProdutoDigitado.setBounds(108, 66, 139, 20);
		contentPane.add(ProdutoDigitado);
		ProdutoDigitado.setColumns(10);
		
		JLabel lblValor = new JLabel("Valor:");
		lblValor.setBounds(63, 115, 35, 14);
		contentPane.add(lblValor);
		
		ValorDigitado = new JTextField();
		ValorDigitado.setColumns(10);
		ValorDigitado.setBounds(108, 112, 139, 20);
		contentPane.add(ValorDigitado);
		
		JLabel Quantidade = new JLabel("Quantidade:");
		Quantidade.setBounds(27, 167, 71, 14);
		contentPane.add(Quantidade);
		
		QuantidadeDigitado = new JTextField();
		QuantidadeDigitado.setColumns(10);
		QuantidadeDigitado.setBounds(108, 164, 139, 20);
		contentPane.add(QuantidadeDigitado);
		
		Resultado = new JTextArea();
		Resultado.setEditable(false);
		Resultado.setBounds(253, 64, 159, 120);
		contentPane.add(Resultado);
		
		JButton btnEnviar = new JButton("Enviar");
		btnEnviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				exibir();
			
				}
		});
		btnEnviar.setBounds(95, 220, 100, 30);
		contentPane.add(btnEnviar);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int limpar = JOptionPane.showConfirmDialog(btnLimpar, 
						"Deseja limpar?",
						"Limpar o texto",
						JOptionPane.YES_NO_OPTION);
				if (limpar == JOptionPane.YES_OPTION) {
					ProdutoDigitado.setText("");
					ValorDigitado.setText("");
					QuantidadeDigitado.setText("");
					
				}
			}
		});
		btnLimpar.setBounds(205, 220, 100, 30);
		contentPane.add(btnLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int sair = JOptionPane.showConfirmDialog(Projeto.this,
						"Deseja realmente sair?",
						"Confirmar saída",
						JOptionPane.YES_NO_OPTION);
				
				if (sair == JOptionPane.YES_OPTION) {
					System.exit(0);
					
				}
			}
		});
		btnSair.setBounds(315, 220, 100, 30);
		contentPane.add(btnSair);
		
		JButton LimparTexto = new JButton("Excluir");
		LimparTexto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {int limpar = JOptionPane.showConfirmDialog(btnLimpar, 
					"Deseja limpar?",
					"Limpar o texto",
					JOptionPane.YES_NO_OPTION);
			if (limpar == JOptionPane.YES_OPTION) {
				Resultado.setText("");
				
			}
				
			}
		});
		LimparTexto.setBounds(303, 189, 82, 20);
		contentPane.add(LimparTexto);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(415, 0, 19, 250);
		contentPane.add(scrollPane);
		

	}
	public void exibir() {
		
		
		String valorString = ValorDigitado.getText().trim().replace(",", ".");
		String quantidadeString = QuantidadeDigitado.getText().trim();
		String dadoProduto = ProdutoDigitado.getText().trim();
		
		Resultado.setText("");
		
		if (!valorString.isEmpty() && !quantidadeString.isEmpty() && !dadoProduto.isEmpty()) {
			Double dadoValor = Double.parseDouble(valorString);
			int dadoQuantidade = Integer.parseInt(quantidadeString);
			if(dadoValor < 0 || dadoQuantidade < 0) {
				JOptionPane.showMessageDialog(null, "Valor indefinido");
				
			}else {
				double valorTotal = dadoQuantidade * dadoValor;
				
				Resultado.setText(
					    "Nome do produto: " + dadoProduto + "\n" +
					    "Valor do produto: " + String.format("%.2f", dadoValor) + "\n" +
					    "Quantidade do produto: " + dadoQuantidade + "\n" +
					    "Valor total: " + String.format("%.2f", valorTotal)
					);
				
			}
			
		}else {
			JOptionPane.showMessageDialog(null, "Campo vazio");
			return;
			
		}
	
	
		
		
	}
}
