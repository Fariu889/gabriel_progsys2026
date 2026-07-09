package aula_8.P_O_O.Atividades.ATV4;

import java.util.Scanner;

public class TesteAluno {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		Aluno aluno1 = new Aluno();
		int menu;

		System.out.println("Insira seu nome:");
		aluno1.nome = dado.nextLine();

		System.out.println("Insira seu curso:");
		aluno1.curso = dado.nextLine();

		System.out.println("Insira sua primeira nota:");
		aluno1.nota1 = dado.nextDouble();
		if (aluno1.nota1 < 0 || aluno1.nota1 > 10) {
			System.out.println("Valor inválido");
		} else {
			System.out.println("Insira sua segunda nota:");
			aluno1.nota2 = dado.nextDouble();
		}
		if (aluno1.nota2 < 0 || aluno1.nota2 > 10) {
			System.out.println("Valor inválido");
		} else {

			do {

				System.out.println("Bem - vindo\nSelecione qual opção que deseja " + aluno1.nome);
				System.out.println("1 - Calcular média\n2 - Verificar a situação\n3 - Exibir Boletim");
				menu = dado.nextInt();
				dado.nextLine();

				switch (menu) {
				case 1: {
					aluno1.calcularMedia();
					break;

				}
				case 2: {
					System.out.println(aluno1.verificarSituacao());
					break;
				}
				case 3: {
					aluno1.exibirBoletim();
					break;
				}

				default: {
					System.out.println("ERRO\nInsira de 1 a 3.");
					break;
				}

				}
			} while (menu != 0);

		}
		dado.close();
	}

}
