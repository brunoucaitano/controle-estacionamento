package Alg_Ordenacao;

public class InsertionSort<T extends Comparable<T>> implements IOrdenacao<T> {
    @Override
    public void ordenar(T[] vetor) {
        int n = vetor.length;
        for (int i = 1; i < n; i++) {
            T elementoAtual = vetor[i];
            int j = i - 1;
            
            while (j >= 0 && vetor[j].compareTo(elementoAtual) > 0) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = elementoAtual;
        }
    }
    public void imprimirVetor(T[] vetor) {
        for (T elemento : vetor) {
            System.out.print(elemento + " ");
        }
        System.out.println();
    }
}
