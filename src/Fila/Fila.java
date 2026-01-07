package Fila;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Fila<T> implements IFila<T> {
    int contElementos;
    NoDupEnc<T> noCabeca;

    public Fila() {
        noCabeca = new NoDupEnc<T>(null);
        contElementos = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private NoDupEnc<T> aux = noCabeca.getProximo();

            public boolean hasNext() {
                return aux != null;
            }

            public T next() {
                if (hasNext()) {
                    T elemento = aux.getElemento();
                    aux = aux.getProximo();
                    return elemento;
                }
                throw new NoSuchElementException();
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override
    public void limpar() {
        noCabeca = new NoDupEnc<T>(null);
        contElementos = 0;
    }

    @Override
    public int tamanho() {
        return contElementos;
    }

    @Override
    public boolean estaVazia() {
        return contElementos == 0;
    }

    @Override
    public boolean contem(T elemento) {
        NoDupEnc<T> atual = noCabeca.getProximo();
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    @Override
    public int distancia(T elemento) {
        NoDupEnc<T> atual = noCabeca.getProximo();
        int distancia = 0;
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                return distancia;
            }
            atual = atual.getProximo();
            distancia++;
        }
        return -1;
    }

    @Override
    public T remover() {
        if (estaVazia()) {
            throw new IllegalStateException("Fila vazia. Não é possível remover.");
        }
        T elemento = getInicio().getElemento();
        if (contElementos == 1) {
            this.limpar();
        } else {
            noCabeca.setProximo(getInicio().getProximo());
            contElementos--;
        }
        return elemento;
    }

    @Override
    public void enfileirar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento nulo não permitido.");
        }
        NoDupEnc<T> novoNo = new NoDupEnc<>(elemento);
        if (this.estaVazia()) {
            noCabeca.setAnterior(novoNo);
            noCabeca.setProximo(novoNo);
        } else {
            NoDupEnc<T> ultimo = noCabeca.getAnterior();
            ultimo.setProximo(novoNo);
            novoNo.setAnterior(ultimo);
            noCabeca.setAnterior(novoNo);
        }
        contElementos++;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        NoDupEnc<T> atual = noCabeca.getProximo();
        while (atual != null) {
            sb.append(atual.getElemento());
            if (atual.getProximo() != null) {
                sb.append(", ");
            }
            atual = atual.getProximo();
        }
        sb.append("]");
        return sb.toString();
    }

    public NoDupEnc<T> getInicio() {
        return noCabeca.getProximo();
    }

    public NoDupEnc<T> getFim() {
        return noCabeca.getAnterior();
    }
}
