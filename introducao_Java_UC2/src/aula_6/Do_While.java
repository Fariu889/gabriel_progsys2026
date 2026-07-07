package aula_6;
import java.util.Scanner;
public class Do_While {

	public static void main(String[] args) {
		int condicao = 1, contador = 1;
		Scanner dado = new Scanner(System.in);
		
		do {
			contador++;
			System.out.println("Menu sistema\n"
					+ "1 - CADASTRAR PRODUTO\n"
					+ "2 - LISTAR PRODUTO\n"
					+ "3 - CONSULTAR PRODUTO\n"
					+ "0 - SAIR\nEscolha Uma opção:");
		}while(condicao == 1);

	}

}
