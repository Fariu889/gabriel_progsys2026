package aula_5;
import java.util.Scanner;
public class Desafio5_Classificação_Nota {

	public static void main(String[] args) {
		Scanner point = new Scanner(System.in);
		int nota1, nota2, nota3, media;
		System.out.println("Digite a primeira nota do aluno: ");
		nota1 = point.nextInt();
		if (nota1 > 10 || nota1 < 0) {
			System.out.println("Nota inválida");
		}else {
			System.out.println("Digite a segunda nota do aluno: ");
			nota2 = point.nextInt();
			if (nota2 > 10 || nota2 < 0) {
				System.out.println("Nota inválida");
			}else {
				System.out.println("Digite a terceira nota do aluno: ");
				nota3 = point.nextInt();
				if (nota3 > 10 || nota3 < 0) {
					System.out.println("Nota inválida");
				}else {
					media = (nota1 + nota2 + nota3) / 3;
					if (media >= 7) {
						System.out.println("Sua media é: "+ media +" -- Aprovado");
					} else if (media >= 5) {
						System.out.println("Sua media é: "+ media +" -- Recuperação");
					} else {
						System.out.println("Sua media é: "+ media +" -- Reprovado");
					}
				}
			}
		} point.close();

	}

}
