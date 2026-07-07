package aula_3.aula3atv;
import javax.swing.JOptionPane;

public class JOptionPane_ATV3 {

    public static void main(String[] args) {

        String produto = "Mouse";
        double preco = 39.9;
        int quantidade = 2;
        double total = preco * quantidade;

        String mensagem = String.format( //O String.format() é usado para formatar a mensagem que será exibida na caixa de diálogo.
                "Produto: %s%nPreço: R$ %.2f%nQuantidade: %d%nTotal: R$ %.2f",
                produto,
                preco,
                quantidade,
                total
        );

        JOptionPane.showMessageDialog(null, mensagem);
    }
}
