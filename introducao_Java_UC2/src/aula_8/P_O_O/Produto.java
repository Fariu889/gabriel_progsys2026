package aula_8.P_O_O;

public class Produto {

	public static void main(String[] args) {
		Produto_View produto1 = new Produto_View();
		
		produto1.nome = "Celular";
		produto1.preco = 2499.99;
		produto1.estoque = 20;
		
		produto1.exibirDados();
		
		double total = produto1.calcularValorTotalEstoque();
		
		System.out.printf("Valor total em estoque: R$ %.2f%n", total);

	}

}
