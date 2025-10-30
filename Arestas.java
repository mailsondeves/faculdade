package dijsktras;

public class Arestas {
    private Vertices destino;
    private double peso;

    public Arestas(Vertices destino, double peso) {
        this.destino = destino;
        this.peso = peso;
    }

    public Vertices getDestino() { return destino; }
    public double getPeso() { return peso; }
}
