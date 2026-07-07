package aula_7.DESAFIOS;
import java.util.Scanner;
public class Desafio3_FormadePagamento {

	public static void main(String[] args) {
		 Scanner entrada = new Scanner(System.in);

	        int opcao;

	        System.out.println("===== FORMAS DE PAGAMENTO =====");
	        System.out.println("1 - Dinheiro");
	        System.out.println("2 - PIX");
	        System.out.println("3 - Cartão de crédito");
	        System.out.println("4 - Cartão de débito");
	        System.out.print("Escolha uma opção: ");
	        opcao = entrada.nextInt();


	        switch (opcao) {
	        case 1: {
	        	System.out.println("Pague o Atendente em cédulas de dinheiro");
	        	break;
	        }
	        case 2: {
	        	System.out.println("Aguarde a criação do QR Code para pagamento em PIX");
	        	break;
	        }
	        case 3: {
	        	System.out.println("Insira o cartão na maquineta para o pagamento no crédito");
	        	break;
	        }
	        case 4: {
	        	System.out.println("Insira o cartão na maquineta para o pagamento no débito");
	        	break;
	        }
	        default:
				System.out.println("Opção inválida");
				break;
			
	        }

	        entrada.close();

	}

	}
