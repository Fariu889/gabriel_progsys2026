package aula_8.P_O_O;

public class Pessoa_View {

	public static void main(String[] args) {
		Pessoa pessoa1= new Pessoa();
		Pessoa pessoa2= new Pessoa();
		pessoa1.nome = "Gabriel Rodrigues";
		pessoa1.idade = 28;
		pessoa1.nacionalidade = "Brasileiro";
		pessoa1.sexo = "Masculino";
		pessoa1.profissao = "Programador";
		pessoa1.peso = 102.80;
		pessoa1.altura = 1.80;
		
		pessoa2.nome = "Francisco Edualdo";
		pessoa2.idade = 58;
		pessoa2.nacionalidade = "Brasileiro";
		pessoa2.sexo = "Masculino";
		pessoa2.profissao = "Autonomo";
		pessoa2.peso = 68.25;
		pessoa2.altura = 1.68;
		
		
		pessoa1.exibirPessoa();
		pessoa1.exibirPessoasExtras();
		
		pessoa2.exibirPessoa();
		pessoa2.exibirPessoasExtras();
		
		

	}

}
