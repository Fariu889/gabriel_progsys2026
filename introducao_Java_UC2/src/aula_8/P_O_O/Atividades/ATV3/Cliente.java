package aula_8.P_O_O.Atividades.ATV3;

public class Cliente {
	String nome, email,telefone,cidade;
	
	void exibirDados() {
		System.out.println("O nome do cliente é: " + nome);
		System.out.println("O e-mail do cliente é: " + email);
		System.out.println("O telefone do cliente é: " + telefone);
		System.out.println("A cidade do cliente é: " + cidade);
		
		
	}
	void ValidarEmail() {
		if (email.contains("@")) {
			System.out.println("Email válido --- " + email.toLowerCase());
			
		}else {
			System.out.println("Email inválido --- " + email.toLowerCase() + "\nInsira o email corretamente.");
			
		}
	}
	
	void alterarTelefone(String novoTelefone) {
		if (novoTelefone == "" || novoTelefone.length() > 9) {
			System.out.println("Telefone inválido.\nCorrriga o telefone");
		}
		this.telefone = novoTelefone;
	}
	String alteradoTelefone() { 
		System.out.println("Número de telefone alterado com sucesso.");
		return telefone;
		}

}
