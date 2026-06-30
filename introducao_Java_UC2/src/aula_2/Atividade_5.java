package aula_2;
import java.util.Scanner;
public class Atividade_5 {
	public static void main(String[] args) {
		String funcionario, cargo;
		double salario;
		
		Scanner dado = new Scanner(System.in);
		System.out.println("Cadastramento de Funcionários");
		
		System.out.println("Insira o nome do funcionário:");
		funcionario = dado.nextLine();
		
		System.out.println("Insira o cargo do " + funcionario + ":");
		cargo = dado.nextLine();
		
		System.out.println("Insira o salário deste " + cargo + ":");
		salario = dado.nextDouble();
		
		System.out.println("O " + funcionario + " com o cargo de " + cargo + " com o salário de " + salario);
		
		dado.close();
		
	}

}
