package aula_6.Licao1;

import java.util.Scanner;

public class While_SenhaSimples {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		String senha = "1234", senhadigitada = "";
		int limite = 3, contador = 0, tentativa = limite;

		while (contador++ < limite) {
			System.out.print("Limite de tentativas: " + limite + " de " + (tentativa--) + "\nDigite a senha: ");
			senhadigitada = dado.nextLine();

			if (contador > limite) {
				System.out.println("Acesso bloqueado");
			} else if (contador == limite) {
				System.out.println("Limite excedido: Acesso Bloqueado");
			} else if (!senhadigitada.equals(senha)) {
				System.out.println("Senha incorreta. Tente Novamente");
			} else {
				System.out.println("Acesso liberado");
				break;
			}
		}
		dado.close();
	}

}
