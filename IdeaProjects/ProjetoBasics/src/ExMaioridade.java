import javax.swing.*;

public class ExMaioridade {
    public static void main(String[] args) {

        //Crie um algoritmo capaz de obter o nome e a idade do usuário e validade:
        //Se for MAIOR ou IGUAL a 18, exiba a informação
        //           "Olá <nome>, você é maior de idade!"
        //Se for MENOR que 18, exiba a informação
        //           "Olá <nome>, você é menor de idade!"


        JOptionPane panel = new JOptionPane();

        JOptionPane.showMessageDialog(null, "Bem Vindo Garanhão!");

        String nome = JOptionPane.showInputDialog("Digite seu nome:");

        String idadeTexto = JOptionPane.showInputDialog("Digite a sua idade:");

        int idade = Integer.parseInt(idadeTexto);

        String mensagem = "";

        if (idade >= 18) {
         mensagem = "Olá " + nome + "! Você é MAIOR de idade!";

        JOptionPane.showMessageDialog(null, mensagem);
        } else {
            mensagem = "Olá " + nome + "! Você é MENOR de idade!";


            JOptionPane.showMessageDialog(null, mensagem);
        }

    }
}
