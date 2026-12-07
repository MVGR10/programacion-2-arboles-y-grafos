package Grafos;

import TDAs.*;
public class EjerciciosGrafos {

    public static boolean estanConectados(Grafo g, String v1, String v2) {
        String[] alcanzables = Recorridos.bfs(g, v1);

        for (int i = 0; i < alcanzables.length; i++) {
            if (alcanzables[i].equals(v2)) {
                return true;
            }
        }
        return false;
    }

    public static int componentesConexas(Grafo g) {
        int n = g.cantidadVertices();
        boolean[] visitadoGlobal = new boolean[n];
        int cantidadComponentes = 0;

        for (int i = 0; i < n; i++) {
            if (!visitadoGlobal[i]) {
                cantidadComponentes++;

                String[] componente = Recorridos.dfsRecursivo(g, g.etiquetaDe(i));

                for (int j = 0; j < componente.length; j++) {
                    int indiceAlcanzado = g.indiceDe(componente[j]);
                    visitadoGlobal[indiceAlcanzado] = true;
                }
            }
        }
        return cantidadComponentes;
    }

    public static int caminoMasCorto(Grafo g, String origen, String destino) {
        int n = g.cantidadVertices();
        int inicio = g.indiceDe(origen);
        int objetivo = g.indiceDe(destino);

        if (inicio == objetivo) return 0;

        int[] distancias = new int[n];
        for (int i = 0; i < n; i++) {
            distancias[i] = -1;
        }

        ColaTDA cola = new ColaEstaticaVB(n);
        distancias[inicio] = 0;
        cola.encolar(inicio);

        while (!cola.esVacia()) {
            int actual = cola.desencolar();

            if (actual == objetivo) {
                return distancias[actual];
            }

            int[] vecinos = g.vecinosPorIndice(actual);
            for (int i = 0; i < vecinos.length; i++) {
                if (distancias[vecinos[i]] == -1) {
                    distancias[vecinos[i]] = distancias[actual] + 1;
                    cola.encolar(vecinos[i]);
                }
            }
        }
        return -1;
    }
}