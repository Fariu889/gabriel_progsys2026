package aula_6.Licao2;
import java.util.Scanner;
public class Desafio7_ValidarIdade {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		int idade;
		while(true) {
			System.out.println("Insira sua idade:");
			idade = dado.nextInt();
			if (idade <= 0) {
				System.out.println("ERRO - Idade Inválida");
			}else {
				System.out.println("Sua idade é: " + idade);
				break;
			}
		}
	
		dado.close();
		

	}

}
