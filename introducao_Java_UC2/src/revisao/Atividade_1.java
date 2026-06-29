package revisao;
import java.util.Scanner;
public class Atividade_1 {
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
		
		System.out.println("Digite sua profrissão:");
		profissao = input.nextLine();
		
		System.out.println("Digite sua idade:");
		idade = input.nextInt();
		input.nextLine();
		
		System.out.println("Os dados inseridos foram: " + nome + "\n"  + email + "\n" + cidade + "\n" + profissao + "\n"  + idade);
		
		input.close();
		
		
	}

}
