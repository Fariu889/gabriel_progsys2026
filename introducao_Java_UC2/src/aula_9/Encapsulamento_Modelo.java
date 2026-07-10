package aula_9;

public class Encapsulamento_Modelo {
	/*
	 * private double estoque = 200;
	 * 
	 * void exibir(){ System.out.println("A quantidade no estoque é: " + estoque);
	 * 
	 * }
	 */

	private String nome;
	private double preco, valortotal;
	private int estoque = 200, estoqueanterior, entrada, saida;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco >= 0) {
			this.preco = preco;
		} else {
			System.out.println("Preço não pode ser negativo");
		}
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		if (estoque < 0) {
			System.out.println("Estoque não pode ser negativo");
		} else {
			entrada = estoque;
			estoqueanterior = this.estoque;
			this.estoque = estoqueanterior + estoque;
		}
	}
	public void setSaida(int saida) {
		if(saida > estoque && saida < 0) {
			System.out.println("Saída inconsitente");
		}else {
		this.saida = saida;
		estoque -= saida;
		valortotal = this.estoque * preco;
		}
	}
	public void exibirDados() {
		System.out.println("Produto: " + nome);
		System.out.printf("Preço: R$ %.2f%n", preco);
		System.out.println("Entrada: " + entrada);
		System.out.println("Saída de: " + saida);
		System.out.println("Estoque anterior: " + estoqueanterior);
		System.out.printf("Valor total: R$ %.2f%n", valortotal);
		System.out.println("Estoque atual: " + estoque);
	}

}
