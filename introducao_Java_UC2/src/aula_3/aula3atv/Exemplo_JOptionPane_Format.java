package aula_3.aula3atv;

import javax.swing.JOptionPane;

public class Exemplo_JOptionPane_Format {

    public static void main(String[] args) {

        String produto = "Mouse";
        double preco = 39.9;
        int quantidade = 2;
        double total = preco * quantidade;

        String mensagem = String.format(
                "Produto: %s%nPreço: R$ %.2f%nQuantidade: %d%nTotal: R$ %.2f",
                produto,
                preco,
                quantidade,
                total
        );

        JOptionPane.showMessageDialog(null, mensagem);
    }
}

