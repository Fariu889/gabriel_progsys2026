package aula_5.Aula;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
public class Data_Hora {

	public static void main(String[] args) {
		
		LocalDate data = LocalDate.now();
		LocalTime hora = LocalTime.now();
		LocalDateTime dataHora = LocalDateTime.now();
		
		System.out.println("Data atual: " + data);
		System.out.println("Hora atual: " + hora);
		System.out.println("Data e hora atual: " + dataHora);
		

	}

}
