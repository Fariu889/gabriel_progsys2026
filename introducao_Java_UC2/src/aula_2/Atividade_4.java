package aula_2;
import java.util.Scanner;
public class Atividade_4 {
	public static void main(String[] args) {
		String nome, email;
		long telefone;
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Bem-vindo\nCadastramento de conta\nInsira seu nome abaixo:");
		nome = input.nextLine();
		
		System.out.println("Insira seu e-mail:");
		email = input.nextLine();
		
		System.out.println("Insira teu telefone:");
		telefone = input.nextLong();
		
		System.out.println("Cadastramento concluído com sucesso\nDados inserido:\n" + nome + "\n" + email + "\n" + telefone);
		
		input.close();
		
}
}
