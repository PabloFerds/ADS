import java.util.ArrayList;
import java.util.List;

public class Grafo<T> {
    private List<Vertice<T>> vertices;
    private List<Aresta<T>> arestas;

    public Grafo() {
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
    }

    public void adicionarVertice(T dado){
Vertice<T> novoNertice = new Vertice<T>(dado);

    }


}
