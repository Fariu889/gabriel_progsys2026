package aula_8.P_O_O;

public class Produto_View {

    String nome;
    double preco;
    int estoque;

    void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Estoque: " + estoque);
    }

    double calcularValorTotalEstoque() {
        return preco * estoque;
    }
}
