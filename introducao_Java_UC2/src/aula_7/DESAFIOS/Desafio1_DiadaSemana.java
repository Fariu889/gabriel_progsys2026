package aula_7.DESAFIOS;

import java.util.Scanner;

public class Desafio1_DiadaSemana {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int dia;

        System.out.print("Digite um número de 1 a 7: ");
        dia = entrada.nextInt();

        switch (dia) {
		case 1: {
			System.out.println("Segunda-feira");
			break;
			}
		case 2: {
			System.out.println("Terça-feira");
			break;
		}
		case 3: {
			System.out.println("Quarta-feira");
			break;
		}
		case 4: {
			System.out.println("Quinta-feira");
			break;
		}
		case 5: {
			System.out.println("Sexta-feira");
			break;
		}
		case 6: {
			System.out.println("Sabádo");
			break;
		}
		case 7: {
			System.out.println("Domingo");
			break;
		}
		default:
			System.out.println("Opção inválida");
			break;
			
			
		}

        entrada.close();
    }
}
