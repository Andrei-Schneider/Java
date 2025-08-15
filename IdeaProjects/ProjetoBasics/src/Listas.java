import java.util.ArrayList;
import java.util.List;

public class Listas {
    public static void main(String[] args) {

        //const listaNumeros = [];


        //Lista com tipo especifico
        List<String> listaAlunos = new ArrayList<>();

        listaAlunos.add("Jack");
        listaAlunos.add("Beagle");
        listaAlunos.add("Bigol");
        listaAlunos.add("Bivol");
        listaAlunos.add("Beatle");
        listaAlunos.add("Bichou");

        String index = "";


        //Como imprimir determinado item da lista
        System.out.println(listaAlunos.get(2));

        //Descobrir se a lista está vazia
        System.out.println(listaAlunos.isEmpty());

        //Descobrir o index de um elemento
        System.out.println("Index " + index);

        //Remover um elemento da lista
        listaAlunos.remove("Bob");

        //Imprimir a lista através de um laço de repetição
        for (String aluno : listaAlunos) {
            System.out.println(aluno);

//Retorna a quantidade de elementos da lista
            int tamanholista = listaAlunos.size();
            System.out.println("Tamanho da lista" + tamanholista);
        }
    }
}
