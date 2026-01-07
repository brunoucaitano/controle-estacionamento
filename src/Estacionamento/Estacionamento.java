package Estacionamento;

import Pilha.Pilha;
import Fila.Fila;
import Alg_Ordenacao.InsertionSort;
import Carro.ICarro;

public class Estacionamento implements IEstacionamento {
    private static final int CAPACIDADE_MAXIMA = 4;
    private Pilha<ICarro> vagas;
    private Fila<ICarro> filaEspera;

    public Estacionamento() {
        vagas = new Pilha<>();
        filaEspera = new Fila<>();
    }

    @Override
    public void estacionarCarro(ICarro carro) {
        if (vagas.tamanho() < CAPACIDADE_MAXIMA) {
            vagas.empilhar(carro);
            System.out.println("Estacionando carro com placa " + carro.getPlaca());
        } else {
            filaEspera.enfileirar(carro);
            System.out.println("Estacionamento cheio. Carro com placa " + carro.getPlaca() + " adicionado à fila de espera.");
        }
    }

    @Override
    public void removerCarro(String placa) {
        if (vagas.estaVazia()) {
            System.out.println("Erro: Estacionamento vazio.");
            return;
        }

        Pilha<ICarro> temp = new Pilha<>();
        boolean encontrado = false;

        while (!vagas.estaVazia()) {
            ICarro carroTopo = vagas.desempilhar();
            if (carroTopo.getPlaca().equals(placa)) {
                System.out.println("Removendo carro com placa " + placa);
                encontrado = true;
                break;
            } else {
                temp.empilhar(carroTopo);
            }
        }

        while (!temp.estaVazia()) {
            vagas.empilhar(temp.desempilhar());
        }

        if (!encontrado) {
            System.out.println("Erro: Carro com placa " + placa + " não está no estacionamento.");
        } else {
            if (!filaEspera.estaVazia()) {
                ICarro carroDaFila = filaEspera.remover();
                vagas.empilhar(carroDaFila);
                System.out.println("Carro da fila com placa " + carroDaFila.getPlaca() + " estacionado.");
            }
        }
    }

    @Override
    public void relatorioDiario() {
        System.out.println("\nRelatório dos carros na faixa única em ordem de chegada:");

        int tamanho = vagas.tamanho();
        ICarro[] vetor = (ICarro[]) new ICarro[tamanho];
        
        for (int i = tamanho - 1; i >= 0; i--) {
            vetor[i] = vagas.desempilhar();
        }

        InsertionSort<ICarro> sorter = new InsertionSort<>();
        sorter.ordenar(vetor);

        for (ICarro carro : vetor) {
            System.out.println("Placa: " + carro.getPlaca() + " | Chegada: " + carro.getHorarioChegada());
            vagas.empilhar(carro);
        }
    }



    @Override
    public String toString() {
        StringBuilder estado = new StringBuilder();
        estado.append("Vagas ocupadas (faixa única):\n");
        estado.append(vagas.toString());

        estado.append("\nFila de espera:\n");
        if (filaEspera.estaVazia()) {
            estado.append("A fila de espera está vazia.\n");
        } else {
            estado.append(filaEspera.toString());
        }
        return estado.toString();
    }
}
