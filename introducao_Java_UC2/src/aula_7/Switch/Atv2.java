package aula_7.Switch;
import java.util.Scanner;
public class Atv2 {
	public static void main(String[] args) {
		int opcao = -1;
		int condicao;
		Scanner dado = new Scanner(System.in);
		System.out.println("Digite um Número:");
		
if (dado.hasNextInt()) {
			
			opcao = dado.nextInt();
			
			switch (opcao) {
			case 1: {
				
				System.out.println("Opção 1 selecionada");
				break;
				
			}
			case 2: {
				
				System.out.println("Opção 2 selecionada");
				break;
				
			}
			case 3: {
				
				System.out.println("Opção 3 selecionada");
				break;
				
			}
			default:
				System.out.println("Opção não disponivel");
				break;
			}
			
		}else {
			System.out.println("Não é um número");
			
		}
	}

}
