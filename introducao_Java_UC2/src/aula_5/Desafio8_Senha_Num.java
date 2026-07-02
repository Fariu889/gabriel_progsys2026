package aula_5;
import java.util.Scanner;
public class Desafio8_Senha_Num {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		String senha;
		senha = "2026";
		System.out.println("Digite a senha:");
		senha = dado.nextLine();
		if (senha.equals("2026")) {
			System.out.println("Senha correta");
		} else {
			System.out.println("Senha incorreta");
		}dado.close();

	}

}
