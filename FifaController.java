package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Stack;

public class FifaController implements IFifaController {

    @Override
    public Stack<String> empilhaBrasileiros(String caminho, String nome) throws IOException {
        Stack<String> pilha = new Stack<>();
        FileReader fr = new FileReader(caminho + nome);
        BufferedReader br = new BufferedReader(fr);

        String linha = br.readLine();

        while ((linha = br.readLine()) != null) {
            String[] dados = linha.split(",");
            String nacionalidade = dados[3];
            if (nacionalidade.equals("Brazil")) {
                pilha.push(linha);
            }
        }
        br.close();
        fr.close();
        return pilha;
    }

    @Override
    public void desmpilhaBonsBrasileiros(Stack<String> pilha) throws IOException {
        while (!pilha.isEmpty()) {
            String linha = pilha.pop();
            String[] dados = linha.split(",");
            String nome = dados[0];
            int overall = Integer.parseInt(dados[7]);
            if (overall > 80) {
                System.out.println(nome + " - Overall: " + overall);
            }
        }
    }

    @Override
    public LinkedList<String> listaRevelacoes(String caminho, String nome) throws IOException {
        LinkedList<String> lista = new LinkedList<>();
        FileReader fr = new FileReader(caminho + nome);
        BufferedReader br = new BufferedReader(fr);

        String linha = br.readLine();

        while ((linha = br.readLine()) != null) {
            String[] dados = linha.split(",");
            int idade = Integer.parseInt(dados[2]);
            if (idade <= 20) {
                lista.add(linha);
            }
        }
        br.close();
        fr.close();
        return lista;
    }

    @Override
    public void buscaListaBonsJovens(LinkedList<String> lista) throws IOException {
        for (int i = lista.size() - 1; i >= 0; i--) {
            String linha = lista.get(i);
            String[] dados = linha.split(",");
            String nome = dados[0];
            int idade = Integer.parseInt(dados[2]);
            int overall = Integer.parseInt(dados[7]);

            if (idade <= 20 && overall > 80) {
                System.out.println(nome + " - Idade: " + idade + " - Overall: " + overall);
            }
        }
    }
}
