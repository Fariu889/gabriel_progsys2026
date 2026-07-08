package aula_7.DESAFIOS;

import java.util.Scanner;

public class Desafio6_ClassificacaodeProduto {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String produto;
        int categoria;

        System.out.print("Digite o nome do produto: ");
        produto = entrada.nextLine();

        System.out.println("===== CATEGORIAS =====");
        System.out.println("1 - Informática");
        System.out.println("2 - Papelaria");
        System.out.println("3 - Alimentos");
        System.out.println("4 - Limpeza");
        System.out.println("5 - Vestuário");
        System.out.print("Escolha a categoria: ");
        categoria = entrada.nextInt();

        switch (categoria) {
		case 1: {
			System.out.println("O(A) " + produto + " está na categoria Informática");
			break;
		}
		case 2: {
			System.out.println("O(A) " + produto + " está na categoria Papelaria");
			break;
		}
		case 3: {
			System.out.println("O(A) " + produto + " está na categoria Alimentos");
			break;
		}
		case 4: {
			System.out.println("O(A) " + produto + " está na categoria Limpeza");
			break;
		}
		case 5: {
			System.out.println("O(A) " + produto + " está na categoria Vestuário");
			break;
		}
		default:
			System.out.println("Essa opção não existe.");
		}

        entrada.close();
    }
}
