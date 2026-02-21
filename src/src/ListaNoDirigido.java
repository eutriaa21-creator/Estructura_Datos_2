package lista;

import java.util.ArrayList;

public class ListaNoDirigido {

    static char[] nodos = {'A', 'B', 'C', 'D'};
    static ArrayList<Character>[] lista = new ArrayList[nodos.length];

    public static void main(String[] args) {

        inicializar();

        agregarArista('A', 'B');
        agregarArista('B', 'C');
        agregarArista('C', 'D');
        agregarArista('D', 'A');

        mostrar();
    }

    public static void inicializar() {
        for (int i = 0; i < nodos.length; i++) {
            lista[i] = new ArrayList<>();
        }
    }

    public static int obtenerIndice(char nodo) {
        for (int i = 0; i < nodos.length; i++) {
            if (nodos[i] == nodo) {
                return i;
            }
        }
        return -1;
    }

    public static void agregarArista(char origen, char destino) {

        int i = obtenerIndice(origen);
        int j = obtenerIndice(destino);

        if (i == -1 || j == -1) {
            System.out.println("Nodo inválido");
            return;
        }

        
        lista[i].add(destino);
        lista[j].add(origen);
    }

    public static void mostrar() {

        System.out.println("Lista de Adyacencia (No Dirigido)");

        for (int i = 0; i < nodos.length; i++) {
            System.out.print(nodos[i] + " -> ");
            for (char vecino : lista[i]) {
                System.out.print(vecino + " ");
            }
            System.out.println();
        }
    }
}
