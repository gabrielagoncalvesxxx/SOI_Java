package view;

import controller.FifaController;
import controller.IFifaController;
import java.util.LinkedList;
import java.util.Stack;

public class Principal {
    public static void main(String[] args) {
        IFifaController fc = new FifaController();

        String caminho = "C:\\TEMP\\";
        String nome = "data.csv";

        try {
            Stack<String> pilha = fc.empilhaBrasileiros(caminho, nome);
            fc.desmpilhaBonsBrasileiros(pilha);

            LinkedList<String> lista = fc.listaRevelacoes(caminho, nome);
            fc.buscaListaBonsJovens(lista);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
