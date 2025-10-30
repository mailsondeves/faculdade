package dijsktras;

import java.util.ArrayList;
import java.util.List;

public class Vertices {
    private String nome;
    private List<Arestas> adjacentes;
    private boolean visitado;
    private double distancia;
    private Vertices anterior;

    public Vertices(String nome) {
        this.nome = nome;
        this.adjacentes = new ArrayList<>();
        this.distancia = Double.MAX_VALUE; 
        this.visitado = false;
    }

    public void adicionarAresta(Arestas aresta) {
        adjacentes.add(aresta);
    }

    public String getNome() { return nome; }
    public List<Arestas> getAdjacentes() { return adjacentes; }
    public boolean isVisitado() { return visitado; }
    public void setVisitado(boolean visitado) { this.visitado = visitado; }
    public double getDistancia() { return distancia; }
    public void setDistancia(double distancia) { this.distancia = distancia; }
    public Vertices getAnterior() { return anterior; }
    public void setAnterior(Vertices anterior) { this.anterior = anterior; }
}
