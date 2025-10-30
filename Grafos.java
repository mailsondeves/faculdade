package dijsktras;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Grafos {
    private List<Vertices> vertices;

    public Grafos() {
        vertices = new ArrayList<>();
    }

    public void adicionarVertice(Vertices v) {
        vertices.add(v);
    }

    public void adicionarAresta(Vertices origem, Vertices destino, double peso) {
        origem.adicionarAresta(new Arestas(destino, peso));
    }

    public void dijkstra(Vertices origem) {
        origem.setDistancia(0);
        PriorityQueue<Vertices> fila = new PriorityQueue<>((a, b) -> Double.compare(a.getDistancia(), b.getDistancia()));
        fila.add(origem);

        while (!fila.isEmpty()) {
            Vertices atual = fila.poll();
            if (atual.isVisitado()) continue;
            atual.setVisitado(true);

            for (Arestas aresta : atual.getAdjacentes()) {
                Vertices vizinho = aresta.getDestino();
                double novaDistancia = atual.getDistancia() + aresta.getPeso();

                if (novaDistancia < vizinho.getDistancia()) {
                    vizinho.setDistancia(novaDistancia);
                    vizinho.setAnterior(atual);
                    fila.add(vizinho);
                }
            }
        }
    }

    public void mostrarMenorCaminho(Vertices destino) {
        List<Vertices> caminho = new ArrayList<>();
        for (Vertices v = destino; v != null; v = v.getAnterior()) {
            caminho.add(0, v);
        }

        System.out.print("Menor caminho: ");
        for (Vertices v : caminho) {
            System.out.print(v.getNome() + " ");
        }
        System.out.println("\nDistância total: " + destino.getDistancia());
    }
}
