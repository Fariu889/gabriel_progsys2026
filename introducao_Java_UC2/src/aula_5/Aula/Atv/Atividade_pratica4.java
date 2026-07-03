package aula_5.Aula.Atv;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.Period;
public class Atividade_pratica4 {

	public static void main(String[] args) {
		Scanner cs = new Scanner(System.in);
		System.out.println("Insira sua data de nascimento:(dd/MM/yyyy)");
		String dado = cs.nextLine();
		
		
		DateTimeFormatter formatado = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate hoje = LocalDate.now();
		LocalDate anos = LocalDate.parse(dado,formatado);
		Period periodo = Period.between(anos, hoje);
		
		System.out.println("Você tem: " + periodo.getYears() + " anos");
		
		cs.close();
		

	}

}
