package aula_5;
import java.util.Scanner;
import java.util.Locale;
import java.text.NumberFormat;
public class Desafio9_Desconto_Valor_Compra {

	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		Locale brasil = Locale.of("pt", "BR");
		NumberFormat real = NumberFormat.getCurrencyInstance(brasil);
		double compra, desconto, valorFinal;
		
		
		System.out.println("Insira o valor da sua compra:");
		compra = dado.nextDouble();
		
		if (compra >= 500) {
			desconto = (compra * 10 / 100);
			valorFinal = compra - desconto;
			System.out.println("O valor da sua compra com desconto de: " + real.format(desconto) + "\nSerá de:" + real.format(valorFinal));
			
		}else if (compra >= 300) {
			desconto =(compra * 5 / 100);
			valorFinal = compra - desconto;
			System.out.println("O valor da sua compra com desconto de: "+ real.format(desconto) + "\nSerá de:" + real.format(valorFinal));
		}else {
			System.out.println("O valor da sua compra é:" + real.format(compra));
		}dado.close();
	}

}
