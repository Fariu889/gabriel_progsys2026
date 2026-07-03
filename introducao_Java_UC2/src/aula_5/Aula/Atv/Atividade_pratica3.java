package aula_5.Aula.Atv;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Atividade_pratica3 {
	public static void main(String[] args) {
		
		Scanner dados = new Scanner(System.in);
		LocalDateTime data = LocalDateTime.now();
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm:ss");
		
		System.out.print("Digite seu email:");
		String email = dados.nextLine();
		
		System.out.print("Email cadastrado com sucesso: " + email  +" em "+ data.format(formatado));
		
		dados.close();
		
	}

}
