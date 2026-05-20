package br.com.projeto.service;

import br.com.projeto.model.Produto;

public class BubbleSort {

    public static void bubbleSort(Produto[] lista) {
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                if (lista[j].id > lista[j + 1].id) {
                    Produto temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
    }
}