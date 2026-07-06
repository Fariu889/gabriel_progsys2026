package aula_6.Licao3;

public class Array_for {

	public static void main(String[] args) {
		double [] notas = {8.5, 7.7, 9.2};
		double soma = 0;
		double media;
		
		for (int x = 0; x < notas.length; x++) {
			soma = soma + notas[x];}
		media = soma / notas.length;
		
		System.out.printf("Média do aluno: %.2f%n", media);
		
		// for para repetição
		
				String [] pessoas = {"Ana", "Roberta", "Fernando"};
				
				for(int i = 0; i < pessoas.length; i++) {
					
					System.out.println((i+1) + " - Repetição - " + pessoas[i]);
				}
				System.out.println("Nome: " + pessoas[0]);
		
		

	}

}
