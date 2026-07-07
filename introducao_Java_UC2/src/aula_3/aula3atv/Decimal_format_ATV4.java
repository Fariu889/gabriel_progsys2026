package aula_3.aula3atv;
import java.text.DecimalFormat;
public class Decimal_format_ATV4 {
	public static void main(String[] args) {
		
		double numero = 1234567.89;
		double valor = 1234.5;

        DecimalFormat formato1 = new DecimalFormat("0.00");
        DecimalFormat formato2 = new DecimalFormat("#,##0.00");
        DecimalFormat formato3 = new DecimalFormat("R$ #,##0.00");

        System.out.println(formato1.format(valor));
        System.out.println(formato2.format(valor));
        System.out.println(formato3.format(valor));

		DecimalFormat formato = new DecimalFormat("#,###.00");
		// O padrão "#,###.00" indica que queremos separar os milhares com vírgula e exibir duas casas decimais.
		String numeroFormatado = formato.format(numero);
		// O método format() da classe DecimalFormat é usado para formatar o número de acordo com o padrão especificado.
		System.out.println("Número formatado: " + numeroFormatado);
		
	}

}
