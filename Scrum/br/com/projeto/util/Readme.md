# Sistema de Gerenciamento de Produtos

## Projeto Integrador — Scrum + Desenvolvimento Modular

Este projeto foi desenvolvido em Java como uma aplicação de console para gerenciamento de produtos.  
O objetivo principal é aplicar, na prática, conceitos de algoritmos de busca, algoritmos de ordenação e estrutura de dados utilizando Tabela Hash.

---

## Objetivo do Projeto

Desenvolver um sistema simples para controle de produtos de uma empresa, permitindo:

- Cadastrar produtos
- Listar produtos cadastrados
- Ordenar produtos por ID
- Ordenar produtos por nome
- Buscar produtos usando busca sequencial
- Buscar produtos usando busca binária
- Buscar produtos rapidamente usando tabela hash

---

## Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos
- Estrutura de pacotes
- Aplicação de console
- Metodologia Scrum
- Desenvolvimento modular

---

## Conceitos Aplicados

Durante o desenvolvimento do projeto, foram aplicados os seguintes conceitos:

### Algoritmos de Busca

- Busca Sequencial
- Busca Binária

### Algoritmos de Ordenação

- Bubble Sort
- Selection Sort

### Estrutura de Dados

- Tabela Hash com tratamento de colisão

---

## Estrutura do Projeto

O projeto segue a estrutura obrigatória de pacotes definida para integração entre as equipes:

```text
br.com.projeto
├── model
│   └── Produto.java
├── service
│   ├── ProdutoRepository.java
│   ├── BuscaSequencial.java
│   ├── BuscaBinaria.java
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   └── TabelaHash.java
├── util
│   └── README.md
└── Main.java