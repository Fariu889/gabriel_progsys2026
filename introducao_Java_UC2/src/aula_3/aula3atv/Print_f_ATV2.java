package aula_3.aula3atv;

public class Print_f_ATV2 {
	public static void main(String[] args) {
		//Teste de formatação de saída com printf
	
		double preco = 59.9;
		String nome = "Caneta";
		int quantidade = 5;
		double total = preco * quantidade;
		
		System.out.printf("Preço: R$%.2f%n",preco);
		//O %s é usado para formatar Strings e o %.2f para números de ponto flutuante com duas casas decimais.
		System.out.printf("Produto: %s%n",nome);
		//O %s é usado para formatar Strings
		System.out.printf("Quantidade: %d%n",quantidade);
		//O %d para inteiros
		System.out.printf("Total: R$%.2f%n",total);
		
	}

}
