package aula_1;
import java.util.Scanner;
public class Revisao_Atividade {
	public static void main(String[] args) {
		String nome, email, cidade, profissao;
		int idade;
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite seu nome:");
		nome = input.nextLine();
		
		System.out.println("Digite seu email:");
		email = input.nextLine();
		
		System.out.println("Digite sua cidade:");
		cidade = input.nextLine();
		
		System.out.println("Digite sua profissão:");
		profissao = input.nextLine();
		
		System.out.println("Digite sua idade:");
		idade = input.nextInt();
		input.nextLine();
		
		System.out.println("Os dados inseridos foram: \n" + nome + "\n"  + email + "\n" + cidade + "\n" + profissao + "\n"  + idade);
		
		input.close();
		
		
	}

}
