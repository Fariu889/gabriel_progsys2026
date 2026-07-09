package aula_8.P_O_O.Atividades.ATV3;

public class Testecliente {

	public static void main(String[] args) {
		Cliente teste = new Cliente();
		
		teste.nome = "Gabriel";
		teste.email = "gabrielfgm@hotmail.com";
		teste.cidade = "Itaitinga";
		teste.telefone = "998135082";
		
		teste.exibirDados();
		
		teste.ValidarEmail();
		
		teste.alterarTelefone("998489839");
		
		System.out.println (teste.alteradoTelefone());

	}

}
