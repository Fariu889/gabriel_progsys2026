package aula_3;
import java.util.Scanner;
public class Atividade_Cadastro_livros {
	public static void main(String[] args) {
		String nomeAluno, curso, cidade;
		int idade;
		boolean matriculaAtiva = true;
		
		Scanner dado = new Scanner(System.in);
		
		System.out.println("Bem vindo\nCadastramento de aluno\nInsira o nome do aluno:");
		nomeAluno = dado.nextLine();
		
		System.out.println("Insira o curso do " + nomeAluno + ":");
		curso = dado.nextLine();
		
		System.out.println("Insira a idade do " + nomeAluno + ":");
		idade = dado.nextInt();
		dado.nextLine();
		
		System.out.println("Insira a cidade do " + nomeAluno + ":");
		cidade = dado.nextLine();
		
		System.out.println("A matrícula está:");
		matriculaAtiva = dado.nextBoolean();
		
		System.out.println("Cadastro feito com sucesso\nSeja bem vindo: " + nomeAluno + "\nNo curso: " + curso + "\nCom a idade: "+ idade+ "\nNa cidade: " + cidade + "\nA matrícula está:" + matriculaAtiva);
		
		dado.close();
	}

}
