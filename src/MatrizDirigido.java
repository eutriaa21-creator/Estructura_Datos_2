package matriz;


public class GrafoMatrizDirigido {

    private int[][] matriz;
    private int totalVertices;

    public GrafoMatrizDirigido(int totalVertices) {
        this.totalVertices = totalVertices;
        matriz = new int[totalVertices][totalVertices];

        // Inicializar matriz en 0
        for (int i = 0; i < totalVertices; i++) {
            for (int j = 0; j < totalVertices; j++) {
                matriz[i][j] = 0;
            }
        }
    }

    public void insertarArista(int origen, int destino) {

        if (!esValido(origen) || !esValido(destino)) {
            System.out.println("No se puede agregar la arista: vértice inválido.");
            return;
        }

        if (existeArista(origen, destino)) {
            System.out.println("La conexión ya estaba registrada.");
            return;
        }

        matriz[origen][destino] = 1;
    }

    private boolean existeArista(int origen, int destino) {
        return matriz[origen][destino] == 1;
    }

    private boolean esValido(int vertice) {
        return vertice >= 0 && vertice < totalVertices;
    }

    public void imprimir() {
        System.out.println("Representación en Matriz:");

        for (int i = 0; i < totalVertices; i++) {
            for (int j = 0; j < totalVertices; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
