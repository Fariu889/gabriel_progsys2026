package aula_5;
import java.util.Scanner;
public class Desafio2_Num_P_N_Zero {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		
		int numero;
		System.out.println("Digite um número:");
		numero = dado.nextInt();
		if (numero > 0) {
			System.out.println("O número " + numero + " é positivo.");
		} else if (numero < 0) {
			System.out.println("O número " + numero + " é negativo.");
		} else {
			System.out.println("O número é zero.");
		}
		dado.close();

	}

}
