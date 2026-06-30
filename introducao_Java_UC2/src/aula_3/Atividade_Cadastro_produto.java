package aula_3;
import java.util.Scanner;
public class Atividade_Cadastro_produto {
	public static void main(String[] args) {
		String nomeProduto, categoria, codigo;
		int quant;
		double preco;
		
		Scanner dado = new Scanner(System.in);
		
		System.out.println("Bem vindo\nCadastramento de aluno\nInsira o nome do aluno:");
		nomeProduto = dado.nextLine();
		
		System.out.println("Insira :");
		categoria = dado.nextLine();
		
		System.out.println("Insira ");
		quant = dado.nextInt();
		dado.nextLine();
		
		System.out.println(":");
		preco = dado.nextLong();
		dado.nextLine();
		
		System.out.println("Insira :");
		codigo = dado.nextLine();
		
		
		System.out.println("");
		
		dado.close();
	}

}