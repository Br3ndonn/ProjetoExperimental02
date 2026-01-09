package grafo;

import java.util.HashMap;
import java.util.Map;

public class Grafo <T>{
    private Map<T, Vertice<T>> mapaVertices;

    public Grafo() {
        this.mapaVertices = new HashMap<>();

    }

    public void addVertice(T dado) {
        mapaVertices.putIfAbsent(dado, new Vertice<>(dado));
    }

    public void addAresta(T origem, T destino, double peso) {
        Vertice<T> vOrigem = mapaVertices.get(origem);
        Vertice<T> vDestino = mapaVertices.get(destino);

        vOrigem.addAresta(new Aresta<>(vDestino, peso));
    }

    public Vertice<T> getVertice(T dado) {
        return mapaVertices.get(dado);
    }

    public void resetarDistancias() {
        for (Vertice<T> vertice : mapaVertices.values()) {
            vertice.distanciaMinima = Double.POSITIVE_INFINITY;
            vertice.anterior = null;
        }
    }

}
