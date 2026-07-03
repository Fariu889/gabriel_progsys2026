package config;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class ConfigDataHoraBRFormatada {
	
	public String data_HoraFormatada() {
		LocalDateTime data_Hora = LocalDateTime.now();
		DateTimeFormatter data_hora_formatada = DateTimeFormatter.ofPattern("dd/MM/yyyy -- HH:mm:ss");
		String data_horaBR = data_Hora.format(data_hora_formatada);
		
		return data_horaBR;
	}
	public String data_Formatada() {
		LocalDate data = LocalDate.now();
		DateTimeFormatter data_formatada = DateTimeFormatter.ofPattern("dd/MM/yyy");
		String dataBR = data.format(data_formatada);
		
		return "Data: " + dataBR;
	}
	public String hora_Formatada() {
		LocalTime hora = LocalTime.now();
		DateTimeFormatter hora_formatada = DateTimeFormatter.ofPattern("HH:mm:ss");
		String horaBR = hora.format(hora_formatada);
		
		return "Hora: " + horaBR;
	}

}
