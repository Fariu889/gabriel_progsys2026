package aula_5;
import java.util.Scanner;
public class Desafio10_Classificação_de_Produto_por_Preco {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		double salario;
		
		System.out.println("Digite o preço do produto:");
		salario = dado.nextDouble();
		
		if(salario < 2.500) {
			System.out.println("Salário Inicial");
		}else if(salario >= 2.500 && salario < 5.000) {
			System.out.println("Salário Médio");
		}else {
			System.out.println("Salário Alto");
		}dado.close();

	}

}
