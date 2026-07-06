package aula_6;
import java.util.Scanner;
public class While_Scanner {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		int x = 1, contador = 1, limite = 5;
		while(contador++ < limite) {
			System.out.println("Tentativas: " + contador +" de " + limite);
			System.out.println("Digite algo");
			String conteudo = dado.nextLine();
			
			if(contador == limite || conteudo.equals("sair")) {
				x = 0;
			}
			
			
		}
		System.out.println("Sistema Encerrado");
		dado.close();
	}

}
