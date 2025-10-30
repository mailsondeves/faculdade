package dijsktras;

public class Main {
    public static void main(String[] args) {
       
        Vertices A = new Vertices("A");
        Vertices B = new Vertices("B");
        Vertices C = new Vertices("C");
        Vertices D = new Vertices("D");
        Vertices E = new Vertices("E");

       
        Grafos grafo = new Grafos();

        grafo.adicionarVertice(A);
        grafo.adicionarVertice(B);
        grafo.adicionarVertice(C);
        grafo.adicionarVertice(D);
        grafo.adicionarVertice(E);

        
        grafo.adicionarAresta(A, B, 6);
        grafo.adicionarAresta(A, D, 1);
        grafo.adicionarAresta(D, B, 2);
        grafo.adicionarAresta(D, E, 1);
        grafo.adicionarAresta(B, E, 2);
        grafo.adicionarAresta(B, C, 5);
        grafo.adicionarAresta(E, C, 5);

        
        grafo.dijkstra(A);

        
        grafo.mostrarMenorCaminho(C);
    }
}
