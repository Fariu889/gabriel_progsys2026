package aula_9.Encapsulamento;

public class Produto_Modelo {
	
	private String nome;
    private double preco;
    private int estoque;

    //Sempre o nome da classs criada
    public Produto_Modelo (String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
       
    }

    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Estoque: " + estoque);
    }

}
