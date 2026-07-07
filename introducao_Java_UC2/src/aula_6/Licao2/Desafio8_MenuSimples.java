package aula_6.Licao2;

import java.util.ArrayList;
import java.util.Scanner;

public class Desafio8_MenuSimples {

	public static void main(String[] args) {
		ArrayList<String> lista = new ArrayList<String>();
		Scanner dado = new Scanner(System.in);
		int opcao;
		String[] menu = {"1 - Cadastrar","2 - Listar", "3 - Consultar", "0 - Sair", "Escolha um das opções:"};
		String produto;
		String listamenu = "";
		for(int i = 0; i < menu.length;i++) {
			listamenu += menu[i]+"\n";
		}
		
		do {
			System.out.println("====== MENU PRINCIPAL =====\n" + listamenu);
		opcao = dado.nextInt();
			switch (opcao) {
				case 1:
			dado.nextLine();
			
		System.out.println("Insira o nome do Produto:");
		produto = dado.nextLine();
			if (produto== "") {
			System.out.println("Erro");
			}else {
			System.out.println(produto + " cadastrado com sucesso");
			lista.add(produto);
			break;}
				case 2:
			dado.nextLine();
			if (lista.isEmpty()) {
				System.out.println("Nenhum produto cadastrado.");
			}else {
			
			for (String mostraLista : lista) {
			System.out.println("Os produtos cadastrados:\n" + mostraLista);
			}
			break;}
		case 3:
			dado.nextLine();
			if (lista.isEmpty()) {
				System.out.println("Nenhum produto cadastrado.");
			}else {
				System.out.println("===== PRODUTOS CADASTRADOS =====");

                for (int i = 0; i < lista.size(); i++) {
                    System.out.println((i + 1) + " - " + lista.get(i));
                    break;
			}}
		case 0 :
			
			dado.nextLine();
			System.out.println("Sistema Encerrado");
			break;
			
		default:
			dado.nextLine();
			System.out.println("Opção Inválida");
			break;
				
			
		}}
		
		while (opcao !=0);
			
		
		dado.close();
		
	

	}

}
