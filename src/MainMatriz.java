package matriz;
public class MainMatriz {

    public static void main(String[] args) {

        GrafoMatrizDirigido grafo = new GrafoMatrizDirigido(4);

        grafo.insertarArista(0,1);
        grafo.insertarArista(1,2);
        grafo.insertarArista(2,3);
        grafo.insertarArista(3,0);

        grafo.imprimir();
    }
}
