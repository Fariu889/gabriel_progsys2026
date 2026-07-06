package aula_6.Licao2;
import java.util.Scanner;
public class Desafio8_MenuSimples {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		int opcao;
		String[] lista = {"1 - Cadastrar\n","2 - Listar\n", "3 - Consultar\n", "0 - Sair"};
		String produto; 
		
		do {System.out.println("====== MENU PRINCIPAL =====\n" + lista);
		opcao = dado.nextInt();
		switch (opcao) {
		case 1:
		System.out.println("Insira o nome do Produto:");
		produto = dado.nextLine();
		if (produto == "") {
			System.out.println("Erro");
		}else {
			System.out.println(produto + "cadastrado com sucesso");
		}
		}
			
		}while (opcao !=0);

	}

}
