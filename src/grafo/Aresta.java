package grafo;

public class Aresta <T>{
    public Vertice<T> destino;
    public double peso;

    public Aresta(Vertice<T> destino, double peso) {
        this.destino = destino;
        this.peso = peso;
    }
}
