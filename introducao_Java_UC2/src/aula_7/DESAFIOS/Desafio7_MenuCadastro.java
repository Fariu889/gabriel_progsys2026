package aula_7.DESAFIOS;

import java.util.ArrayList;
import java.util.Scanner;

public class Desafio7_MenuCadastro {

	public static void main(String[] args) {
		ArrayList<String> listaCliente = new ArrayList<>();
		ArrayList<String> listaProduto = new ArrayList<>();
		Scanner entrada = new Scanner(System.in);

		int opcao = -1;

		do {
			System.out.println("===== SISTEMA DE CADASTRO =====");
			System.out.println("1 - Cadastrar cliente");
			System.out.println("2 - Cadastrar produto");
			System.out.println("3 - Listar dados");
			System.out.println("4 - Ajuda");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			if (entrada.hasNextInt()) {
				opcao = entrada.nextInt();
				entrada.nextLine();

				switch (opcao) {
				case 1:
					System.out.println("Insira o nome do cliente:");
					String nome = entrada.nextLine();
					listaCliente.add(nome);
					System.out.println(nome + " cadastrado com sucesso");

					break;
				case 2:
					System.out.println("Insira o nome do produto:");
					String produto = entrada.nextLine();
					listaProduto.add(produto);
					System.out.println(produto + " cadastrado com sucesso");

					break;
				case 3:
					System.out.println("Dados Inseridos\nInsira a lista desejada:");
					System.out.println("1 - Lista de cliente\n2 - Lista de produtos");
					int lista = entrada.nextInt();
					if (lista == 1) {
						System.out.println("===== CLIENTES =====");
						for (String clientes : listaCliente) {
							System.out.println(clientes);
						}
					} else if (lista == 2) {
						System.out.println("===== PRODUTOS =====");
						for (String produtos : listaProduto) {
							System.out.println(produtos);
						}
					} else {
						System.out.println("Insira 1 ou 2 para acessar os dados.");
					}

					break;
				case 4:
					System.out.println(
							"Digite 1 para cadastrar o cliente\nDigite 2 para cadastrar o produto\nDigite 3 para acessar clientes ou produtos cadastrados\nDigite 0 para sair do programa.");

					break;
				case 0:
					System.out.println("Sistema Finazalido");
					
					break;

				default:
					System.out.println("Opção inválida:\nInsira de 0 a 4");
					break;
				}

			} else {
				System.out.println("Dado inválido\nInsira de 0 a 4.");
				entrada.next();
				continue;
			}
		} while (opcao != 0);

		entrada.close();
	}
}
