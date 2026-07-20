package controleEstoque.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.ScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;

public class PainelCadastrarProduto extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField Produtotxt;
	private JTextField Valortxt;
	private JTextField Quantidadetxt;
	private JTable TabelaProdutos;
	private DefaultTableModel modeloTabela;

	/**
	 * Create the panel.
	 */
	public PainelCadastrarProduto() {
		setLayout(new BorderLayout(0, 0));
		
		JPanel painelCampos = new JPanel();
		add(painelCampos, BorderLayout.NORTH);
		painelCampos.setLayout(new GridLayout(1, 0, 0, 0));
		
		JLabel Produtolbl = new JLabel("Produto");
		painelCampos.add(Produtolbl);
		
		Produtotxt = new JTextField();
		painelCampos.add(Produtotxt);
		Produtotxt.setColumns(10);
		
		JLabel Valorlbl = new JLabel("Valor");
		painelCampos.add(Valorlbl);
		
		Valortxt = new JTextField();
		painelCampos.add(Valortxt);
		Valortxt.setColumns(10);
		
		JLabel Quantidadelbl = new JLabel("Quantidade");
		painelCampos.add(Quantidadelbl);
		
		Quantidadetxt = new JTextField();
		painelCampos.add(Quantidadetxt);
		Quantidadetxt.setColumns(10);
		
		ScrollPane scrollPaneTabela = new ScrollPane();
		add(scrollPaneTabela, BorderLayout.CENTER);
		
		TabelaProdutos = new JTable();
		add(TabelaProdutos, BorderLayout.SOUTH);

	}
	private void configurarTabela() {
		modeloTabela = new DefaultTableModel() {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		modeloTabela.addColumn("Nº");
	}
}
