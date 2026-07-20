package teste;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class CadastroProdutoTable extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Produtotxt;
	private JLabel LabelValor;
	private JTextField Valortxt;
	private JLabel LabelQuantidade;
	private JTextField Quantidadetxt;
	private JTable TabelaProdutos;
	private DefaultTableModel modeloTabela;
	private int contador = 1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastroProdutoTable frame = new CadastroProdutoTable();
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
	public CadastroProdutoTable() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.menu);
		contentPane.setForeground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel Titulo = new JLabel("Cadastro de Produto");
		Titulo.setHorizontalAlignment(SwingConstants.CENTER);
		Titulo.setFont(new Font("Arial Black", Font.PLAIN, 18));
		Titulo.setBounds(234, 11, 315, 20);
		contentPane.add(Titulo);
		
		JLabel LabelProduto = new JLabel("Produto");
		LabelProduto.setFont(new Font("Arial Black", Font.PLAIN, 14));
		LabelProduto.setHorizontalAlignment(SwingConstants.CENTER);
		LabelProduto.setBounds(59, 90, 153, 30);
		contentPane.add(LabelProduto);
		
		Produtotxt = new JTextField();
		Produtotxt.setBounds(59, 144, 153, 20);
		contentPane.add(Produtotxt);
		Produtotxt.setColumns(10);
		
		
		LabelValor = new JLabel("Valor");
		LabelValor.setFont(new Font("Arial Black", Font.PLAIN, 14));
		LabelValor.setHorizontalAlignment(SwingConstants.CENTER);
		LabelValor.setBounds(308, 90, 153, 30);
		contentPane.add(LabelValor);
		
		Valortxt = new JTextField();
		Valortxt.setColumns(10);
		Valortxt.setBounds(308, 144, 153, 20);
		contentPane.add(Valortxt);
		
		LabelQuantidade = new JLabel("Quantidade");
		LabelQuantidade.setFont(new Font("Arial Black", Font.PLAIN, 14));
		LabelQuantidade.setHorizontalAlignment(SwingConstants.CENTER);
		LabelQuantidade.setBounds(576, 90, 153, 30);
		contentPane.add(LabelQuantidade);
		
		Quantidadetxt = new JTextField();
		Quantidadetxt.setColumns(10);
		Quantidadetxt.setBounds(576, 144, 153, 20);
		contentPane.add(Quantidadetxt);
		
		JButton Excluir = new JButton("Excluir");
		Excluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				excluirProduto();
			}
		});
		Excluir.setBackground(UIManager.getColor("Button.background"));
		Excluir.setForeground(UIManager.getColor("Button.darkShadow"));
		Excluir.setFont(new Font("Tahoma", Font.BOLD, 11));
		Excluir.setBounds(640, 400, 89, 23);
		contentPane.add(Excluir);
		
		JButton Limpar = new JButton("Limpar");
		Limpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampo();
				
			}
		});
		Limpar.setFont(new Font("Tahoma", Font.BOLD, 11));
		Limpar.setForeground(UIManager.getColor("Button.darkShadow"));
		Limpar.setBackground(UIManager.getColor("Button.background"));
		Limpar.setBounds(640, 366, 89, 23);
		contentPane.add(Limpar);
		
		JButton Adicionar = new JButton("Adicionar");
		Adicionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				adicionarProduto();
			}
		});
		Adicionar.setFont(new Font("Tahoma", Font.BOLD, 11));
		Adicionar.setForeground(UIManager.getColor("Button.darkShadow"));
		Adicionar.setBackground(UIManager.getColor("Button.background"));
		Adicionar.setBounds(640, 332, 89, 23);
		contentPane.add(Adicionar);
		
		JButton Sair = new JButton("Sair");
		Sair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sair();
			}
		});
		Sair.setFont(new Font("Tahoma", Font.BOLD, 11));
		Sair.setForeground(UIManager.getColor("Button.darkShadow"));
		Sair.setBackground(UIManager.getColor("Button.background"));
		Sair.setBounds(640, 434, 89, 23);
		contentPane.add(Sair);
		
		JLabel lblNewLabel = new JLabel("--------------");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(69, 119, 131, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("--------------");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_1.setBounds(318, 121, 131, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("-------------------");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_2.setBounds(586, 121, 131, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("--------------");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_3.setBounds(259, 42, 266, 14);
		contentPane.add(lblNewLabel_3);
		
		configurarTabela();

	}
	
	public void adicionarProduto() {
		
		
		try {
			String dadoProduto = Produtotxt.getText().trim();
			String dadoValor = Valortxt.getText().trim().replace(",", ".");
			String dadoQuantidade = Quantidadetxt.getText().trim();
			
			if(!dadoProduto.isEmpty() || !dadoValor.isEmpty() || !dadoQuantidade.isEmpty()) {
				Double valor = Double.parseDouble(dadoValor);
				int quantidade = Integer.parseInt(dadoQuantidade);
				double total = valor * quantidade;
				
				
				if (valor < 0 || quantidade < 0) {
					
					JOptionPane.showMessageDialog(null, "Valor negativo");
					
				}else {
					
					modeloTabela.addRow(new Object[] {contador, dadoProduto, dadoValor, dadoQuantidade, total});
					contador++;
					
					Produtotxt.setText("");
					Valortxt.setText("");
					Quantidadetxt.setText("");
					Produtotxt.requestFocus();
					
				}
			}else {
				JOptionPane.showMessageDialog(null, "Preencha todos os campos");
				Produtotxt.requestFocus();
				return;
			}
			
		} catch (NumberFormatException erro) {
			// TODO: handle exception
		}
		
	}
	
	public void configurarTabela(){
		JScrollPane scrollTabelaProdutos = new JScrollPane();
		scrollTabelaProdutos.setBounds(59, 261, 527, 262);
		contentPane.add(scrollTabelaProdutos);
		
		TabelaProdutos = new JTable();
		scrollTabelaProdutos.setColumnHeaderView(TabelaProdutos);
		scrollTabelaProdutos.setViewportView(TabelaProdutos);
		modeloTabela = new DefaultTableModel();
		
		
		modeloTabela.addColumn("Nº");
		modeloTabela.addColumn("Nome");
		modeloTabela.addColumn("Valor");
		modeloTabela.addColumn("Qt.");
		modeloTabela.addColumn("Total");
		
		TabelaProdutos.setModel(modeloTabela);
		
		TabelaProdutos.getColumnModel().getColumn(0).setPreferredWidth(10);
		TabelaProdutos.getColumnModel().getColumn(1).setPreferredWidth(200);
		TabelaProdutos.getColumnModel().getColumn(2).setPreferredWidth(50);
		TabelaProdutos.getColumnModel().getColumn(3).setPreferredWidth(50);
		TabelaProdutos.getColumnModel().getColumn(4).setPreferredWidth(100);
		
	}
	private void limparCampo(){
		Produtotxt.setText("");
		Valortxt.setText("");
		Quantidadetxt.setText("");
		Produtotxt.requestFocus();
		
	}
	private void excluirProduto(){
		int linhaSelecionada = TabelaProdutos.getSelectedRow();
		
		if (linhaSelecionada == -1) {
			JOptionPane.showInternalMessageDialog(this,
			"Selecione uma linha da tabela para excluir",
			"ATENÇÃO",
			JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		int resposta = JOptionPane.showConfirmDialog(this, 
				"Deseja realmente excluir a linha selecionada?", 
				"Confirmar exclusão", 
				JOptionPane.YES_NO_OPTION);
		if (resposta == JOptionPane.YES_OPTION) {
			modeloTabela.removeRow(linhaSelecionada);
		}
	}
	private void sair() {
		int resposta = JOptionPane.showConfirmDialog(this, 
				"Deseja realmente sair?", 
				"Confirmar saída", 
				JOptionPane.YES_NO_OPTION);
		Window janela = SwingUtilities.getWindowAncestor(this);
		
		if (resposta == JOptionPane.YES_OPTION){
			System.exit(0);
			
		}
		if(janela != null) {
			janela.dispose();
		}
		
	}

}
