package aula_5.Aula.Atv;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Atividade_pratica5 {
	public static void main(String[] args) {
		
		LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("HH:mm:ss -- dd/MM/yyyy");
		String dataFormatada = agora.format(formatado);
		System.out.println("Data e hora atual: " + agora);
		System.out.println("Data e hora atual formatada: " + dataFormatada);
	}

}
