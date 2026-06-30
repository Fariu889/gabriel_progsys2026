package aula_2;
import java.util.Scanner;
public class Atividade_2 {
	public static void main(String[] args) {
		String aluno;
		int idade;
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite o nome do aluno:");
		aluno = input.nextLine();
		
		System.out.println("Digite a idade do aluno:");
		idade = input.nextInt();
		
		System.out.println("Os dados inseridos são:\nNome do aluno:\n" + aluno + "\nE sua idade é:\n" + idade);
		
		input.close();
	}

}
