package aula_5;
import java.util.Scanner;
public class Estrutura_if_else_ifelse {

	public static void main(String[] args) {
		
		Scanner dado = new Scanner(System.in);
		String produto;
		int estoque;
		int quantidade;
		
		System.out.println("Digite o nome do produto: ");
		produto = dado.nextLine();
		if (produto.isEmpty()) {
			System.out.println("Produto inválido");
		} else {
			System.out.println("Digite a quantidade em estoque: ");
			estoque = dado.nextInt();
			if (estoque < 0) {
				System.out.println("Estoque inválido");
			} else {
				System.out.println("Digite a quantidade desejada: ");
				quantidade = dado.nextInt();
				if (quantidade <= 0) {
					System.out.println("Quantidade inválida");
				} else if (quantidade > estoque) {
					System.out.println("Quantidade indisponível em estoque");
				} else {
					System.out.println("Compra realizada com sucesso\nProduto: " + produto + "\nQuantidade: " + quantidade + "\nEstoque restante: " + (estoque - quantidade));
				}
			}
		}
		
		
		dado.close();

	}

}
