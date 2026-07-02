package aula_5;
import java.util.Scanner;
public class Desafio1_Mariodade {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		int idade;
		
		System.out.println("Digite sua idade:");
		idade = dado.nextInt();
		
		if (idade < 0) {
			System.out.println("Idade inválida");
		} else if (idade < 18) {
			System.out.println("Menor Idade -- Acesso negado");
		} else{
			System.out.println("Maior Idade -- Acesso permitido");
		
		}
		dado.close();
	}

}
