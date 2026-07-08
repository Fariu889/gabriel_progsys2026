package aula_8.P_O_O;

public class Pessoa {

		String nome, nacionalidade, sexo, profissao;
		int idade;
		double altura, peso;
		
		void exibirPessoa() {
			System.out.println("Nome: " + nome);
			System.out.println("Idade: " + idade);
			System.out.println("Nacionalidade: " + nacionalidade);
		}
		
		void exibirPessoasExtras() {
			System.out.println("Sexo: " + sexo );
			System.out.println("Profissão: " + profissao);
			System.out.printf("Altura: %.2f%n" , altura );
			System.out.printf("Peso: %.2f%n" , peso);
			
		}

	

}
