package aula_8.P_O_O.Atividades.ATV4;

public class Aluno {
	
	String nome, curso;
	double nota1, nota2, media;
	
	void calcularMedia() {
		media = (nota1 + nota2)/2;
		if (nota1 > 10 || nota2 > 10 || nota1 < 0 || nota2 < 0 || media < 0 || media > 10) {
			System.out.println("Valor inválido\n --- \nMÉDIA INVÁLIDA");
			
		}else {
		System.out.println("O valor da média das notas: " + nota1 + " e " + nota2 + " = " + media);
		
		}
		
		
	}
	String verificarSituacao() {
		media = (nota1 + nota2)/2;
		
		if (media < 5) {
			return "Você está REPROVADO";
			
		}else if(media >= 5 || media < 7) {
			return "Você está na RECUPERAÇÃO";
			
		}else if (media >=7 || media < 10){
			return "Você está APROVADO";
			
		}else {
			return "Média inválida";
			}
		
		}
void exibirBoletim() {
	media = (nota1 + nota2)/2;
	System.out.println("Aluno: " + nome);
	System.out.println("Curso: " + curso);
	System.out.println("Média: " + media);
	System.out.println("Situação: " + verificarSituacao());
}
}
