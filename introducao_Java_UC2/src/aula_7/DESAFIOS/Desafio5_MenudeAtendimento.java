package aula_7.DESAFIOS;
import java.util.Scanner;
public class Desafio5_MenudeAtendimento {

	public static void main(String[] args) {
		
		        Scanner entrada = new Scanner(System.in);

		        int opcao;

		        System.out.println("===== ATENDIMENTO =====");
		        System.out.println("1 - Vendas");
		        System.out.println("2 - Suporte técnico");
		        System.out.println("3 - Financeiro");
		        System.out.println("4 - Segunda via de boleto");
		        System.out.println("0 - Encerrar");
		        System.out.print("Escolha uma opção: ");
		        opcao = entrada.nextInt();

		        switch (opcao) {
		        case 1: {
		        	System.out.println("Bem-vindo a setor de Vendas.\nQual sua dúvida?");
		        	break;
		        }
		        case 2: {
		        	System.out.println("Bem-vindo ao Suporte técnico.\\nEstá tendo impecilhos na rede?");
		        	break;
		        }
		        case 3: {
		        	System.out.println("Bem-vindo a setor Financeiro.\\nQual sua dúvida?");
		        	break;
		        }
		        case 4: {
		        	System.out.println("Insira o cartão na maquineta para o pagamento no débito");
		        	break;
		        }
		        case 0: {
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


