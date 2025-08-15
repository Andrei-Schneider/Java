import javax.swing.*;

public class ExMenu {
    public static void main(String[] args) {

        String opcao = JOptionPane.showInputDialog("Selecione uma opção:" +
                "\n Opção 1 - Somar" +
                "\n Opção 2 - Imprimir sequencia" +
                "\n Opção 3 - Par / Impar" +
                "\n Opção 4 - Sair");

        int option = Integer.parseInt(opcao);

        switch (option) {
            case 1: {
                String somat1 = JOptionPane.showInputDialog("Digite o primeiro número para somar:");
                String somat2 = JOptionPane.showInputDialog("Digite o segundo número para somar:");

                int soma1 = Integer.parseInt(somat1);
                int soma2 = Integer.parseInt(somat2);

                int resultado = soma1 + soma2;

                JOptionPane.showMessageDialog(null, soma1 + "+" + soma2 + "=" + resultado);
                break;
            }

            case 2: {
                int numeroSeq = Integer.parseInt(JOptionPane.showInputDialog("Digite um número e descubra sua sequência:"));
                String sequencia = "";
                for (int i = 0; i <= numeroSeq; i++) {
                    sequencia += i + "- ";

                }
                JOptionPane.showMessageDialog(null, sequencia);

                break;
            }

            case 3: {
                String parimpartxt = JOptionPane.showInputDialog("Digite um número:");

                int parimpar = Integer.parseInt(parimpartxt);
                String mensagem = "";

                if (parimpar % 2 == 0) {
                    mensagem = "O numero " + parimpar + " é PAR!";
                } else {
                    mensagem = "O numero " + parimpar + " é IMPAR!";
                }
                    JOptionPane.showMessageDialog(null, mensagem);
                break;
            }

            default: {
                JOptionPane.showMessageDialog(null, "Obrigado por jogar!");
            }


        }
    }
}
