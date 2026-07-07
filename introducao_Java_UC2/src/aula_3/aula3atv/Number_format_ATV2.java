package aula_3.aula3atv;
import java.text.NumberFormat;
// A classe NumberFormat é usada para formatar números de acordo com o padrão local, incluindo moeda, porcentagem e outros formatos numéricos.
import java.util.Locale;
// A classe Locale é usada para representar uma localidade específica, incluindo idioma e país. Ela é usada para definir o padrão de formatação de moeda e porcentagem de acordo com a localidade desejada.
public class Number_format_ATV2 {
	public static void main(String[] args) {

        double valor = 1234.5;

        NumberFormat moeda = NumberFormat.getCurrencyInstance();
        // O método getCurrencyInstance() da classe NumberFormat é usado para obter uma instância de formatação de moeda de acordo com o padrão local.

        System.out.println("Valor formatado: " + moeda.format(valor));
        
        Locale brasil = Locale.of("pt", "BR");
        // O objeto Locale é usado para representar uma localidade específica, neste caso, o Brasil. Ele é usado para definir o padrão de formatação de moeda e porcentagem de acordo com a localidade brasileira.
        NumberFormat moedaBrasil = NumberFormat.getCurrencyInstance(brasil);

        System.out.println(moedaBrasil.format(valor));
        
        double desconto = 0.10;

        Locale ceara = Locale.of("pt", "BR");
        //O .of() é um método estático da classe Locale que cria uma instância de Locale com base no idioma e país fornecidos. Neste caso, estamos criando um objeto Locale para o Brasil (pt-BR).
        NumberFormat porcentagem = NumberFormat.getPercentInstance(ceara);
        // O método getPercentInstance() da classe NumberFormat é usado para obter uma instância de formatação de porcentagem de acordo com o padrão local.
        System.out.println("Desconto: " + porcentagem.format(desconto));
    }
}