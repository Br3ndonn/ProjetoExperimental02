package grafo;

import java.util.ArrayList;
import java.util.List;

public class Vertice<T> implements Comparable<Vertice<T>> {
    public T dado;
    public List<Aresta<T>> arestas;

    public double distanciaMinima = Double.POSITIVE_INFINITY;
    public Vertice<T> anterior;

    public Vertice(T dado) {
        this.dado = dado;
        this.arestas = new ArrayList<Aresta<T>>();
    }

    public void addAresta(Aresta<T> aresta) {
        this.arestas.add(aresta);
    }

    @Override
    public int compareTo(Vertice<T> outroVertice) {
        return Double.compare(this.distanciaMinima, outroVertice.distanciaMinima);
    }
}
