package aula_8.P_O_O.Atividades.ATV5;
import java.util.Scanner;
public class TesteContaBancaria {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		ContaBancaria conta1 = new ContaBancaria();
		
		System.out.println("Insira sua conta:");
		conta1.titular = dado.nextLine();

		System.out.println("Insira sua senha:");
		conta1.senha = dado.nextLine();
		
		
		System.out.printf("Bem - vindo\n");
		conta1.exibirDados();
		
		do {
			int menu;
			System.out.println("Bem - vindo\nSelecione qual opção que desejar" + conta1.titular);
			System.out.println("1 - Calcular média\n2 - Verificar a situação\n3 - Exibir Boletim");
			menu = dado.nextInt();
			dado.nextLine();;
			
			while(menu != 0)
		}
		dado.close();
	}

}
