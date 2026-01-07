package Pilha;

import java.util.Iterator;

public interface IPilha<T> {

    public T top();
    public void limpar();
    public int tamanho();
    public boolean estaVazia();
    public boolean contem(T elemento);
    public int distancia(T elemento);
    public T desempilhar();
    public void empilhar(T elemento);
    public String toString();

    Iterator<T> iterator();

}

