package aula_3.aula3atv;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Venda_Formatada {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);

        Locale brasil = Locale.of("pt", "BR");
        NumberFormat moeda = NumberFormat.getCurrencyInstance(brasil);

        String produto;
        double preco;
        int quantidade;
        double percentualDesconto;
        double subtotal;
        double valorDesconto;
        double totalFinal;

        System.out.print("Digite o nome do produto: ");
        produto = entrada.nextLine();

        System.out.print("Digite o preço do produto: ");
        preco = entrada.nextDouble();

        System.out.print("Digite a quantidade: ");
        quantidade = entrada.nextInt();

        System.out.print("Digite o percentual de desconto: ");
        percentualDesconto = entrada.nextDouble();

        subtotal = preco * quantidade;
        valorDesconto = subtotal * percentualDesconto / 100;
        totalFinal = subtotal - valorDesconto;
        

        System.out.println("===== RESUMO DA VENDA =====");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Subtotal: " + moeda.format(subtotal));
        System.out.println("Desconto: " + moeda.format(valorDesconto));
        System.out.println("Total final: " + moeda.format(totalFinal));

        JOptionPane.showMessageDialog(null, String.format(
        		"===== RESUMO DA VENDA =====\n" +
        				"Produto: %s\n" +
        				"Quantidade: %d\n" +
        				"Subtotal: %s\n" +
        				"Desconto: %s\n" +
        				"Total final: %s",
        				produto,
        				quantidade,
        				moeda.format(subtotal),
        				moeda.format(valorDesconto),
        				moeda.format(totalFinal)
        		));
        entrada.close();
    }
}