package br.com.projeto.service;

import br.com.projeto.model.Produto;
import java.util.ArrayList;

public class ProdutoRepository {

    private ArrayList<Produto> listaProdutos;

    public ProdutoRepository() {
        listaProdutos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        listaProdutos.add(produto);
    }

    public void listarProdutos() {
        if (listaProdutos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (Produto produto : listaProdutos) {
                System.out.println(produto);
            }
        }
    }

    public Produto[] getProdutosArray() {
        return listaProdutos.toArray(new Produto[0]);
    }

    public void atualizarLista(Produto[] produtos) {
        listaProdutos.clear();

        for (Produto produto : produtos) {
            listaProdutos.add(produto);
        }
    }

    public void imprimirProdutos(Produto[] produtos) {
        if (produtos.length == 0) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }
}