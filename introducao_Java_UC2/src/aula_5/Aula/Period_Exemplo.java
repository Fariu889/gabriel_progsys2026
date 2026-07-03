package aula_5.Aula;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
public class Period_Exemplo {
	public static void main(String[] args) {
		Scanner hr = new Scanner(System.in);
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.print("Digite a data de nascimento (dd/MM/yyyy): ");
		String nascimento = hr.nextLine();
		
		LocalDate nascimentoFormatado = LocalDate.parse(nascimento, formatado);
		//.parse a data de nascimento para LocalDate usando o formato especificado
		LocalDate hoje = LocalDate.now();
		Period periodo = Period.between(nascimentoFormatado, hoje);
/*Period é uma classe que representa um período de tempo entre duas datas. 
 * O método between() calcula a diferença entre duas datas
 * E retorna um objeto Period que contém a quantidade de anos, meses e dias entre as duas datas. 
 * No caso, estamos calculando a idade da pessoa em anos, meses e dias.
 * 
 */
		System.out.println("Idade: " + periodo.getYears() + " anos");
		
		
		hr.close();
	}

}
