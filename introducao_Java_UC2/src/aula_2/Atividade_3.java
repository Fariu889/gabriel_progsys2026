package aula_2;
import java.util.Scanner;
public class Atividade_3 {
	public static void main(String[] args) {
		String produto;
		double preco;
		int quantidade;
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Bem vindo ao Cadastramento de produtos");
		
		System.out.println("Insira o produto:");
		produto = input.nextLine();
		
		System.out.println("Insira o preço deste produto:");
		preco = input.nextDouble();
		
		System.out.println("Insira a quantidade deste produto:");
		quantidade = input.nextInt();
		
		System.out.println("Cadastramento inserido com sucesso\nOsdados inseridos foram:\n"+ produto + "\n" + preco + "\n" + quantidade);
		
		input.close();
	}

}
