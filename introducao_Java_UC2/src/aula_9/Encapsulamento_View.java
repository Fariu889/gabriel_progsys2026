package aula_9;

public class Encapsulamento_View {

	public static void main(String[] args) {
		Encapsulamento_Modelo produto1 = new Encapsulamento_Modelo();
		
		produto1.setNome("Computador");
		produto1.setPreco(1250.89);
		produto1.setEstoque(27);
		
		produto1.exibirDados();

	}

}
