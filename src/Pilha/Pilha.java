package Pilha;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Pilha<T> implements IPilha<T> {
    private final int tamVetor;
    private T[] V;
    private int vlIncremento;
    private int topo;

    public Pilha() {
        tamVetor = 10;
        V = (T[]) new Object[tamVetor];
        topo = 0;
        vlIncremento = 10;
    }

    @Override
    public T top() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia.");
        }
        return V[topo - 1];
    }

    @Override
    public void limpar() {
        topo = 0;
        for (int i = 0; i < V.length; i++) {
            V[i] = null;
        }
    }

    @Override
    public int tamanho() {
        return topo;
    }

    public void redimencionar() {
        T[] elem = (T[]) new Object[V.length + vlIncremento];
        System.arraycopy(V, 0, elem, 0, V.length);
        V = elem;
    }

    @Override
    public boolean estaVazia() {
        return topo == 0;
    }

    @Override
    public boolean contem(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento inválido.");
        }
        for (int i = 0; i < topo; i++) {
            if (V[i].equals(elemento)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int distancia(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento inválido.");
        }
        for (int i = 0; i < topo; i++) {
            if (V[i].equals(elemento)) {
                return topo - i - 1;
            }
        }
        return -1;
    }

    @Override
    public T desempilhar() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia.");
        }
        T elemento = V[topo - 1];
        V[topo - 1] = null;
        topo--;
        return elemento;
    }

    @Override
    public void empilhar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento inválido.");
        }
        if (topo == V.length) {
            redimencionar();
        }
        V[topo] = elemento;
        topo++;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = topo - 1; i >= 0; i--) {
            sb.append(V[i]);
            if (i > 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int index = topo - 1;

            @Override
            public boolean hasNext() {
                return index >= 0;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return V[index--];
            }
        };
    }
}
