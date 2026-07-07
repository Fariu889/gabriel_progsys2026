package aula_7.DESAFIOS;
import java.util.Scanner;
public class Desafio4_Calculadora {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        double numero1, numero2;
        int opcao;

        System.out.print("Digite o primeiro número: ");
        numero1 = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        numero2 = entrada.nextDouble();

        System.out.println("===== CALCULADORA =====");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.print("Escolha uma opção: ");
        opcao = entrada.nextInt();
		
        switch (opcao) {
        case 1: {
        	double soma = numero1 + numero2;
        	System.out.println("A soma dos " + numero1 + " e "+ numero2 + " é: " + soma);
        	break;
        }
        case 2: {
        	double subtrair = numero1 - numero2;
        	System.out.println("A subtração dos " + numero1 + " e "+ numero2 + " é: " + subtrair);
        	break;
        }
        case 3: {
        	double multiplicar = numero1 * numero2;
        	System.out.println("A multiplicação dos " + numero1 + " e "+ numero2 + " é: " + multiplicar);
        	break;
        }
        case 4: {
        	double divisao = numero1 / numero2;
        	System.out.println("A divisão dos " + numero1 + " e "+ numero2 + " é: " + divisao);
        	break;
        }
        default:
			System.out.println("Opção inválida");
			break;
		
        }
        while(opcao != 0);
entrada.close();
       

	}

}
