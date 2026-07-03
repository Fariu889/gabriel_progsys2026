package aula_5.Aula.Atv;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Atividade_pratica2 {
	public static void main(String[] args) {
		LocalTime hora = LocalTime.now();
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("HH:mm:ss");
		
		System.out.println("Hora atual: " + hora.format(formatado));
		
		
	}

}
