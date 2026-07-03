package aula_5.Aula.Atv;
import java.util.Scanner;
import config.ConfigDataHoraBRFormatada;
//Irá importar a informação do package config
public class Desafio_Cadastro_Cliente_DataHora {

	    // Classe que representa um cliente com nome e e-mail
	    private String nome;
	    // Armazena o nome do cliente

	    private String email;
	    // Armazena o e-mail do cliente

	 
	    // Construtor que recebe nome e e-mail e inicializa os atributos
	    public Desafio_Cadastro_Cliente_DataHora() {
	        // "this.nome" refere-se ao atributo da classe
	        // "nome" é o parâmetro recebido
	        this.nome = nome;

	        // "this.email" refere-se ao atributo da classe
	        // "email" é o parâmetro recebido
	        this.email = email;
	    }

	    // Define o nome do cliente
	    public void setNome(String nome) {
	        // "this.nome" é o atributo da classe
	        // "nome" é o valor recebido como parâmetro
	        this.nome = nome;
	    }

	    // Define o e-mail do cliente
	    public void setEmail(String email) {
	        // "this.email" é o atributo da classe
	        // "email" é o valor recebido como parâmetro
	        this.email = email;
	    }

	    // Retorna o nome do cliente
	    public String getNome() {
	        return nome;
	    }

	    // Retorna o e-mail do cliente
	    public String getEmail() {
	        return email;
	    }
	
		
	public static void main(String[] args) {
		Scanner dado = new Scanner(System.in);
		ConfigDataHoraBRFormatada tempo = new ConfigDataHoraBRFormatada();
		//O tempo será a variável que irá receber a informação
		Desafio_Cadastro_Cliente_DataHora cliente = new Desafio_Cadastro_Cliente_DataHora();

		System.out.print("Insira o seu nome: ");
		String dadoNome = dado.nextLine();
		cliente.setNome(dadoNome);

		System.out.print("Insira o seu e-mail: ");
		String dadoEmail = dado.nextLine();
		cliente.setEmail(dadoEmail);
		if (!dadoEmail.contains("@")) {
			System.out.println("E-mail inválido");
		}else {
		System.out.println("Nome: " + cliente.getNome());
		System.out.println("E-mail: " + cliente.getEmail());
		System.out.println(tempo.data_HoraFormatada());
		//O tempo.data_HoraFormatada() irá deixa a informação que deixei no arquivo para A data e hora padrão
		}

		
		dado.close();

	}

}
