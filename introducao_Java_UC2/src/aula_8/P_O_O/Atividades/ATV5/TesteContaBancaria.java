package aula_8.P_O_O.Atividades.ATV5;

import java.util.Scanner;

public class TesteContaBancaria {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		ContaBancaria conta1 = new ContaBancaria();
		int menu;

		System.out.println("Insira sua conta:");
		conta1.numeroConta = dado.nextLine();

		System.out.println("Insira sua senha:");
		conta1.senha = dado.nextLine();

		
		if(conta1.exibirDados()) {

		do {
			System.out.println("Bem - vindo\nSelecione qual opção que desejar " + conta1.titular + ":");
			System.out.println("1 - Adicionar saldo\n2 - Retirar saldo\n3 - Consultar saldo\n0 - Sair");
			menu = dado.nextInt();
			dado.nextLine();
			
			switch (menu) {
			case 1:
				System.out.println("Insira o valor que queira adicionar no saldo:");
				conta1.depositar(dado.nextDouble());
				
				break;
			case 2:
				System.out.println("Insira o valor que queira retirar do saldo:");
				conta1.sacar(dado.nextDouble());
				
				break;
			case 3:
				conta1.consultarSaldo();
				
				break;
			case 0:
				System.out.println("Programa encerrado");
				dado.close();
				
				break;

			default:
				System.out.println("Digito inválido\nInsira de 0 a 3");
				break;
			}

		} while (menu != 0);}
		else {
			System.out.println("Acesso Negado");
		}
		dado.close();
	}

}
