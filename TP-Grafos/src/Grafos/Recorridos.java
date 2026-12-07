package Grafos;

import TDAs.ColaTDA;
import TDAs.ColaEstaticaVB;
import TDAs.PilaTDA;
import TDAs.PilaEstatica;

// Parte 3 - Recorridos del grafo
// Se usan la Cola (ColaEstaticaVB) y la Pila (PilaEstatica) del TP1
public class Recorridos {

    // 3.1 BFS - recorrido en anchura usando la Cola
    // pre:  origen pertenece al grafo
    // post: devuelve las etiquetas en el orden en que fueron visitadas
    // Costo: O(n^2) por la matriz (cada vertice se procesa una vez y se recorre su fila)
    public static String[] bfs(Grafo g, String origen) {
        int n = g.cantidadVertices();
        boolean[] visitado = new boolean[n];
        String[] orden = new String[n];
        int cant = 0;

        ColaTDA cola = new ColaEstaticaVB(n);
        int inicio = g.indiceDe(origen);
        visitado[inicio] = true;
        cola.encolar(inicio);

        while (!cola.esVacia()) {
            int actual = cola.desencolar();
            orden[cant] = g.etiquetaDe(actual);
            cant++;

            // se encolan los vecinos que todavia no se visitaron
            int[] vecinos = g.vecinosPorIndice(actual);
            for (int i = 0; i < vecinos.length; i++) {
                if (!visitado[vecinos[i]]) {
                    visitado[vecinos[i]] = true;
                    cola.encolar(vecinos[i]);
                }
            }
        }
        return recortar(orden, cant);
    }

    // 3.2 DFS - recorrido en profundidad recursivo
    // pre:  origen pertenece al grafo
    // post: devuelve las etiquetas en el orden en que fueron visitadas
    // Costo: O(n^2) (una llamada por vertice y en cada una se recorre su fila)
    public static String[] dfsRecursivo(Grafo g, String origen) {
        int n = g.cantidadVertices();
        boolean[] visitado = new boolean[n];
        String[] orden = new String[n];

        int cant = dfsVisitar(g, g.indiceDe(origen), visitado, orden, 0);
        return recortar(orden, cant);
    }

    // visita v, guarda su etiqueta en la posicion pos y sigue por cada vecino sin visitar
    // devuelve la siguiente posicion libre del arreglo orden
    private static int dfsVisitar(Grafo g, int v, boolean[] visitado, String[] orden, int pos) {
        visitado[v] = true;
        orden[pos] = g.etiquetaDe(v);
        pos++;

        int[] vecinos = g.vecinosPorIndice(v);
        for (int i = 0; i < vecinos.length; i++) {
            if (!visitado[vecinos[i]]) {
                pos = dfsVisitar(g, vecinos[i], visitado, orden, pos);
            }
        }
        return pos;
    }

    // 3.3 DFS iterativo usando la Pila en lugar de la recursion
    // pre:  origen pertenece al grafo
    // post: devuelve las etiquetas en el orden en que fueron visitadas
    // Costo: O(n^2)
    public static String[] dfsIterativo(Grafo g, String origen) {
        int n = g.cantidadVertices();
        boolean[] visitado = new boolean[n];
        String[] orden = new String[n];
        int cant = 0;

        // un vertice se puede apilar mas de una vez (una por cada vecino que lo apila)
        // por eso la capacidad es n*n
        PilaTDA pila = new PilaEstatica(n * n + 1);
        pila.apilar(g.indiceDe(origen));

        while (!pila.esVacia()) {
            int actual = pila.desapilar();

            // si ya se visito por otro camino no se hace nada
            if (!visitado[actual]) {
                visitado[actual] = true;
                orden[cant] = g.etiquetaDe(actual);
                cant++;

                int[] vecinos = g.vecinosPorIndice(actual);
                for (int i = 0; i < vecinos.length; i++) {
                    if (!visitado[vecinos[i]]) {
                        pila.apilar(vecinos[i]);
                    }
                }
            }
        }
        return recortar(orden, cant);
    }

    // devuelve un arreglo solo con las primeras cant posiciones
    private static String[] recortar(String[] arr, int cant) {
        String[] res = new String[cant];
        for (int i = 0; i < cant; i++) {
            res[i] = arr[i];
        }
        return res;
    }

    // arma un texto con el recorrido separado por " -> " para imprimirlo
    public static String mostrar(String[] recorrido) {
        String texto = "";
        for (int i = 0; i < recorrido.length; i++) {
            if (i > 0) {
                texto = texto + " -> ";
            }
            texto = texto + recorrido[i];
        }
        return texto;
    }
}
