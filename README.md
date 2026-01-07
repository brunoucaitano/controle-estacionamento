# 🚗 Sistema de Controle de Estacionamento

Este projeto é uma atividade prática acadêmica que simula o gerenciamento de um estacionamento, utilizando estruturas de dados clássicas para resolver problemas do mundo real, como fluxo de chegada, saída e ordenação de veículos.

## 📋 Descrição do Problema
O sistema gerencia o fluxo de carros utilizando diferentes regras de armazenamento e prioridade:
- **Entrada/Saída:** Gerenciada por estruturas de Fila e Pilha.
- **Relatórios:** Organizados através de algoritmos de ordenação.

## 🛠️ Estruturas de Dados Implementadas

O projeto utiliza as seguintes estruturas, conforme os requisitos da atividade:

1.  **Pilha (Stack):** Implementada utilizando **Vetor (Array)**. 
    - Utilizada para situações de LIFO (Last-In, First-Out), como o acesso a vagas onde um carro bloqueia o outro.
2.  **Fila (Queue):** Implementada utilizando **Lista Duplamente Encadeada Circular**.
    - Utilizada para gerenciar a ordem de chegada (FIFO - First-In, First-Out).
3.  **Algoritmo de Ordenação:** Implementação de **Insertion Sort**.
    - Utilizado para gerar relatórios diários de veículos.

## ⚙️ Funcionalidades
- [x] Cadastro de veículos (Interface `ICarro`).
- [x] Controle de fluxo de entrada e saída (Interface `IEstacionamento`).
- [x] Tratamento de casos extremos (Fila cheia/vazia).
- [x] Geração de relatórios ordenados.

## 🚀 Como Executar
Para rodar o projeto, você precisará ter o **JDK** instalado em sua máquina.
