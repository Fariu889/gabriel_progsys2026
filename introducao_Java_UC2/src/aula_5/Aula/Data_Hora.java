package aula_5.Aula;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
public class Data_Hora {

	public static void main(String[] args) {
		
		LocalDate data = LocalDate.now();
		LocalTime hora = LocalTime.now();
		LocalDateTime dataHora = LocalDateTime.now();
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		/*
		 * Formatação de data e hora:
		 * dd - dia com dois dígitos
		 * MM - mês com dois dígitos
		 * yyyy - ano com quatro dígitos
		 * HH - hora com dois dígitos (formato 24h)
		 * mm - minutos com dois dígitos
		 * ss - segundos com dois dígitos
		 */
		System.out.println("Data atual: " + data);
		System.out.println("Hora atual: " + hora);
		System.out.println("Data e hora atual: " + dataHora);
		System.out.println("Data e hora atual formatada: " + dataHora.format(formatado));
		

	}

}
