package grafo;

import java.util.*;

public class Djikstra<T>{
    public void calcularMenorCaminho(Grafo<T> grafo, T dadoOrigem) {
        // Resetar todas as distâncias antes de calcular
        grafo.resetarDistancias();

        Vertice<T> origem = grafo.getVertice(dadoOrigem);

        origem.distanciaMinima = 0;

        PriorityQueue<Vertice<T>> filaPrioridade = new PriorityQueue<>();
        filaPrioridade.add(origem);

        while (!filaPrioridade.isEmpty()) {
            Vertice<T> atual = filaPrioridade.poll();
            for (Aresta<T> aresta : atual.arestas) {
                Vertice<T> vizinho = aresta.destino;
                double novaDistancia = atual.distanciaMinima + aresta.peso;

                if (novaDistancia < vizinho.distanciaMinima) {
                    filaPrioridade.remove(vizinho);
                    vizinho.distanciaMinima = novaDistancia;
                    vizinho.anterior = atual;
                    filaPrioridade.add(vizinho);
                }
            }
        }
    }
    public List<T> getCaminhoPara(Vertice<T> destino) {
        List<T> caminho = new ArrayList<>();
        for (Vertice<T> v = destino; v != null; v = v.anterior) {
            caminho.add(v.dado);
        }
        Collections.reverse(caminho);
        return caminho;
    }
}
