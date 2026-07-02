package aula_5;
import java.util.Scanner;
public class Desafio6_Verificar_Estoque {

	public static void main(String[] args) {
		Scanner codigo = new Scanner(System.in);
		
		String produto;
		int estoque, quantidade;
		
		System.out.println("Digite o nome do produto: ");
		produto = codigo.nextLine();
		if (produto.isEmpty()) {
			System.out.println("Produto inválido");
		} else {
			System.out.println("Digite a quantidade em estoque: ");
			estoque = codigo.nextInt();
			if (estoque < 0) {
				System.out.println("Estoque inválido");
			} else {
				System.out.println("Digite a quantidade desejada: ");
				quantidade = codigo.nextInt();
				if (quantidade <= 0) {
					System.out.println("Quantidade inválida");
				} else if (quantidade > estoque) {
					System.out.println("Quantidade indisponível em estoque");
				} else {
					System.out.println("Venda autorizada\nProduto: " + produto + "\nQuantidade: " + quantidade + "\nEstoque restante: " + (estoque - quantidade));
				}
			}
		} codigo.close();

	}

}
