package aula_5;
import java.util.Scanner;
public class Estrutura_if_else_ifelse_Login {
	public static void main(String[] args) {
		
		Scanner dado = new Scanner(System.in);
		String usuario;
		String senha;
		
		System.out.println("Digite o nome do usuário: ");
		usuario = dado.nextLine();
		if (usuario.isEmpty()) {
			System.out.println("Usuário inválido");
		} else {
			System.out.println("Digite a senha: ");
			senha = dado.nextLine();
			if (senha.isEmpty()) {
				System.out.println("Senha inválida");
			} else if (usuario.equals("admin") && senha.equals("1234") || usuario.equals("visitante") && senha.equals("novato")) {
				System.out.println("Login realizado com sucesso\nUsuário: " + usuario);
			} else {
				System.out.println("Usuário ou senha incorretos");
			}
		}
		
		
		dado.close();
	}

}
