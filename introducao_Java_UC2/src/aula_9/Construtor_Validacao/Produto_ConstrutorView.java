package aula_9.Construtor_Validacao;

public class Produto_ConstrutorView {

	public static void main(String[] args) {
		Produto_ConstrutorModelo produto1 = new Produto_ConstrutorModelo("Notebook", 4999.99, 15);
		Produto_ConstrutorModelo produto2 = new Produto_ConstrutorModelo("Mouse", -150.69, -10);

		
		System.out.println("===== Produto 1 =====");
		produto1.exibirDados();
		
		System.out.println();
		
		System.out.println("===== Produto 2 =====");
		produto2.exibirDados();
		
	}

}
