package br.com.projeto.service;

import br.com.projeto.model.Produto;
import java.util.ArrayList;
import java.util.LinkedList;

public class TabelaHash {

    private ArrayList<LinkedList<Produto>> tabela;
    private int tamanho;

    public TabelaHash(int tamanho) {
        this.tamanho = tamanho;
        this.tabela = new ArrayList<>();

        for (int i = 0; i < tamanho; i++) {
            tabela.add(new LinkedList<>());
        }
    }

    private int funcaoHash(int id) {
        return id % tamanho;
    }

    public void inserir(Produto p) {
        int indice = funcaoHash(p.id);
        tabela.get(indice).add(p);
    }

    public Produto buscar(int id) {
        int indice = funcaoHash(id);

        for (Produto produto : tabela.get(indice)) {
            if (produto.id == id) {
                return produto;
            }
        }

        return null;
    }

    public void imprimirTabela() {
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Índice " + i + ": ");

            if (tabela.get(i).isEmpty()) {
                System.out.println("vazio");
            } else {
                for (Produto produto : tabela.get(i)) {
                    System.out.print(produto.nome + " -> ");
                }
                System.out.println("null");
            }
        }
    }
}