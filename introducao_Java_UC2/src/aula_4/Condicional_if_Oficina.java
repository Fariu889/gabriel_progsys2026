package aula_4;
import java.util.Scanner;
import javax.swing.JOptionPane;
public class Condicional_if_Oficina {

	public static void main(String[] args) {
		
		Scanner dado = new Scanner(System.in);
		double media;
		int nota1, nota2, nota3;
		boolean matriculado = true;
		
		System.out.println("Digite a primeira nota do aluno: ");
		nota1 = dado.nextInt();
		if (nota1 > 10 || nota1 < 0) {
			JOptionPane.showMessageDialog(null, "Nota inválida" + !matriculado);
		}
		System.out.println("Digite a segunda nota do aluno: ");
		nota2 = dado.nextInt();
		if (nota2 > 10 || nota2 < 0) {
			JOptionPane.showMessageDialog(null, "Nota inválida" + !matriculado);
		}
		System.out.println("Digite a terceira nota do aluno: ");
		nota3 = dado.nextInt();
		if (nota3 > 10 || nota3 < 0) {
			JOptionPane.showMessageDialog(null, "Nota inválida" + !matriculado);
		}
		
		media = (nota1 + nota2 + nota3) / 3;
		
		if (media > 10 || media < 0) {
			JOptionPane.showMessageDialog(null, "Média inválida" + !matriculado);
		}else if (media >= 7) {
			JOptionPane.showMessageDialog(null, media +  " --- Aprovado\n" + matriculado);
		} else if (media >= 5) {
			JOptionPane.showMessageDialog(null, media + " --- Recuperação\n" + matriculado);
		} else {
			JOptionPane.showMessageDialog(null, media + " --- Reprovado\n" + matriculado);
		}

		dado.close();
	}

}
