package aula_2;
import java.util.Scanner;
public class Atividade_1 {
	
public static void main(String[] args) {
	String cidade;
	
	Scanner input = new Scanner(System.in);
	
	System.out.println("Digite sua cidade: ");
	cidade = input.nextLine();
	
	System.out.println("O nome da sua cidade é:\n" + cidade);
	
	input.close();
}

}
