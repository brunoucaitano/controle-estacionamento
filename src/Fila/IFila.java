package Fila;

import java.util.Iterator;

public interface IFila<T> {
	
    public void limpar();
    public int tamanho();
    public boolean estaVazia();
    public boolean contem(T elemento);
    public int distancia(T elemento);
    public T remover();
    public void enfileirar(T elemento);
    public String toString();
    public Iterator<T> iterator();
}
