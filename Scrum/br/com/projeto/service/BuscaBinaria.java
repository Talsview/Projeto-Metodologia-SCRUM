package br.com.projeto.service;

import br.com.projeto.model.Produto;

public class BuscaBinaria {

    public static Produto buscaBinaria(Produto[] lista, int id) {
        int inicio = 0;
        int fim = lista.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (lista[meio].id == id) {
                return lista[meio];
            } else if (id < lista[meio].id) {
                fim = meio - 1;
            } else {
                inicio = meio + 1;
            }
        }

        return null;
    }
}