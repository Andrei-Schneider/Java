import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class MainProduto {
    public static void main(String[] args) {

        //  Aplicando o CRUD em list
        // C - Create
        // R- Read
        // U - Update
        // D- Delete

        // Criando a lista do tipo da classe 'Produto'
        List<Produto> produtosLista = new ArrayList<>();

        int opcao = 999;

        String menu = "***** MENU PRODUTO ***** \n" +
                "\n [1] Listar todos" +
                "\n [2] Buscar por código" +
                "\n [3] Adicionar novo" +
                "\n [4] Alterar" +
                "\n [5] Excluir" +
                "\n [0] Sair \n" +
                " ";
        while (opcao!= 0){
            opcao= Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcao) {
                case 0:
                    JOptionPane.showMessageDialog(null,"Saindo do sistema...");
                    opcao=0;
                    break;

                case 1:

                String tabela = "<html><table border=1>" +
                        "<tr>" +
                        "   <th>Código</th>" +
                        "   <th>Nome</th>" +
                        "   <th>Valor</th>" +
                        "</tr>";

                for (Produto produto : produtosLista) {
                    tabela += "" +
                            "<tr>" +
                            "   <td>" + produto.getCodigo() + "</td>" +
                            "   <td>" + produto.getNome() + "</td>" +
                            "   <td>" + produto.getValor() + "</td>" +
                            "</tr>";
                }

                tabela += "</table></html>";

                    if (produtosLista.isEmpty()) {
                        JOptionPane.showMessageDialog(null,"Sem produtos");
                    }else{
                        JOptionPane.showMessageDialog(null,tabela);
                    }
                    break;
                case 2:


                    break;
                case 3:
                    Produto novoProduto = new Produto();
                    int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o codigo do produto"));
                    novoProduto.setCodigo(codigo);

                    novoProduto.setNome(JOptionPane.showInputDialog("Digite o nome do produto"));

                    double novoValor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor"));
                    novoProduto.setValor(novoValor);
                    produtosLista.add(novoProduto);
                    break;
                case 4:

                    

                    break;
                case 5:

                    break;

                default:JOptionPane.showMessageDialog(null,"Opção Invalida o arrombado");


            }
        }



    }

}