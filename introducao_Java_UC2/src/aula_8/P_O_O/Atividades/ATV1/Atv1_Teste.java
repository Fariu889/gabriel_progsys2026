package aula_8.P_O_O.Atividades.ATV1;

public class Atv1_Teste {
	public static void main(String[] args) {
		Atv1 cliente = new Atv1();
		
		cliente.nome = "Gabriel";
		cliente.email = "orodrigues.gabriel@hotmail.com";
		cliente.telefone = "(85) 99813-5082";
		
		cliente.exibirCliente();
	}

}
