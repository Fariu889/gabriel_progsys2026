package aula_5;
import java.util.Scanner;
public class Desafio3_Num_Par_ou_Ímpar {
public static void main(String[] args) {
	Scanner dado = new Scanner(System.in);
			int valor;
			System.out.println("Digite um número:");
			valor = dado.nextInt();
			if (valor % 2 == 0) {
				System.out.println("O número " + valor + " é par.");
			}else if(valor == 0) {
				System.out.println("O número " + valor + " é par");
			}else {
				System.out.println("O número " + valor + " é ímpar.");
			}
			
			dado.close();
}
}
