package aula_8.P_O_O.Atividades.ATV2;

public class Produto {
	
	String nome;
	double preco;
	int estoque = 10;
	
	void exibirDados() {
		System.out.println("Nome do produto: " + nome);
		System.out.println("Preço do produto: " + preco);
		System.out.println("Estoque do produto: " + estoque);
	}
	
	double calcularValorTotalEstoque() {
		
		return preco * estoque;
	}
	void adicionarEstoque(int quantidade) {
		if (quantidade < 0) {
			System.out.println("Valor indenfinido estoque");
		
		}
		else {
			System.out.println("O estoque anterior é: " + estoque);
			estoque += quantidade;
			System.out.println("O estoque atual é: " + estoque);
		}
	}
	void removerEstoque(int quantidade) {
		if (quantidade > estoque || estoque == 0) {
			System.out.println("Estoque insuficiente");
			
		}
		else {
			System.out.println("O estoque anterior é: " + estoque);
			estoque -= quantidade;
			System.out.println("O estoque atual é: " + estoque);
		}
	}

}
