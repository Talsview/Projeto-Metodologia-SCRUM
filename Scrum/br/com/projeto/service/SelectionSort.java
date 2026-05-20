package br.com.projeto.service;

import br.com.projeto.model.Produto;

public class SelectionSort {

    public static void selectionSort(Produto[] lista) {
        for (int i = 0; i < lista.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < lista.length; j++) {
                if (lista[j].nome.compareToIgnoreCase(lista[menor].nome) < 0) {
                    menor = j;
                }
            }

            Produto temp = lista[i];
            lista[i] = lista[menor];
            lista[menor] = temp;
        }
    }
}