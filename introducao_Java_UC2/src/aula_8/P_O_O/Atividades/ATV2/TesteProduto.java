package aula_8.P_O_O.Atividades.ATV2;

public class TesteProduto {

	public static void main(String[] args) {
		Produto produto1 = new Produto();
		
		produto1.nome = "Papel";
		produto1.preco = 49.99;
		
		produto1.exibirDados();
		
		produto1.adicionarEstoque(50);
		
		double total = produto1.calcularValorTotalEstoque();
		
		System.out.printf("Valor total em estoque : R$ %.2f%n" , total);
		
		produto1.removerEstoque(60);
		
		total = produto1.calcularValorTotalEstoque();
		
		System.out.printf("Valor total em estoque : R$ %.2f%n" , total);
		

	}

}
