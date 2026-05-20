package br.com.projeto;

import br.com.projeto.model.Produto;
import br.com.projeto.service.BuscaBinaria;
import br.com.projeto.service.BuscaSequencial;
import br.com.projeto.service.BubbleSort;
import br.com.projeto.service.ProdutoRepository;
import br.com.projeto.service.SelectionSort;
import br.com.projeto.service.TabelaHash;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ProdutoRepository repository = new ProdutoRepository();
        TabelaHash tabelaHash = new TabelaHash(20);

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE PRODUTOS =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Ordenar (Bubble Sort por ID)");
            System.out.println("4 - Ordenar (Selection Sort por Nome)");
            System.out.println("5 - Buscar (Sequencial)");
            System.out.println("6 - Buscar (Binária)");
            System.out.println("7 - Buscar (Hash)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o ID do produto: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Digite o nome do produto: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o preço do produto: ");
                    double preco = scanner.nextDouble();

                    Produto produto = new Produto(id, nome, preco);

                    repository.adicionarProduto(produto);
                    tabelaHash.inserir(produto);

                    System.out.println("Produto cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\nLista de produtos:");
                    repository.listarProdutos();
                    break;

                case 3:
    Produto[] listaBubble = repository.getProdutosArray();

    BubbleSort.bubbleSort(listaBubble);

    repository.atualizarLista(listaBubble);

    System.out.println("\nProdutos ordenados por ID usando Bubble Sort:");
    repository.imprimirProdutos(listaBubble);
    break;

case 4:
    Produto[] listaSelection = repository.getProdutosArray();

    SelectionSort.selectionSort(listaSelection);

    repository.atualizarLista(listaSelection);

    System.out.println("\nProdutos ordenados por nome usando Selection Sort:");
    repository.imprimirProdutos(listaSelection);
    break;

                case 5:
                    Produto[] listaSequencial = repository.getProdutosArray();

                    System.out.print("Digite o ID para buscar: ");
                    int idSequencial = scanner.nextInt();

                    Produto resultadoSequencial = BuscaSequencial.buscaSequencial(listaSequencial, idSequencial);

                    if (resultadoSequencial != null) {
                        System.out.println("Produto encontrado:");
                        System.out.println(resultadoSequencial);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 6:
                    Produto[] listaBinaria = repository.getProdutosArray();

                    BubbleSort.bubbleSort(listaBinaria);
                    repository.atualizarLista(listaBinaria);

                    System.out.print("Digite o ID para buscar: ");
                    int idBinaria = scanner.nextInt();

                    Produto resultadoBinaria = BuscaBinaria.buscaBinaria(listaBinaria, idBinaria);

                    if (resultadoBinaria != null) {
                        System.out.println("Produto encontrado:");
                        System.out.println(resultadoBinaria);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 7:
                    System.out.print("Digite o ID para buscar na tabela hash: ");
                    int idHash = scanner.nextInt();

                    Produto resultadoHash = tabelaHash.buscar(idHash);

                    if (resultadoHash != null) {
                        System.out.println("Produto encontrado na tabela hash:");
                        System.out.println(resultadoHash);
                    } else {
                        System.out.println("Produto não encontrado na tabela hash.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}