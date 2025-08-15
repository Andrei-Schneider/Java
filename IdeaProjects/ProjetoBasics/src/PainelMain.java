import javax.swing.*;

public class PainelMain {
    public static void main(String[] args) {

        //Importar a classe para exibir os paineis
        //e exibr uma mensagem na tela através de um painel
        JOptionPane panel = new JOptionPane();

        //Abre um painel e apenas exibe uma mensagem para o usúario
        JOptionPane.showMessageDialog(null, "Bem Vindo!");

        //Abre um painel para o usuário digitar um valor, captura esse valor e insere na variável corresponte
        String nome = JOptionPane.showInputDialog("Digite seu nome:");

        String codigo = "======";

        String mensagem = "iytui" +
                "Código: " + codigo +
                "/nNome: " + nome;

        //Novamente um painel, porém exibindo uma mensagem dinâmica
        JOptionPane.showMessageDialog(null, mensagem);

        //Mesma mensagem porem com simbolos e titulo
        JOptionPane.showMessageDialog(null, mensagem, "Tela Inicial", JOptionPane.ERROR_MESSAGE);


    }
}
