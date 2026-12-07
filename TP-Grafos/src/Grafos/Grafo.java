package Grafos;

import TDAs.DiccionarioDinamico;

public class Grafo {
    private boolean[][] adyacencia;
    private String[] etiquetas;
    private DiccionarioDinamico indices;
    private int capacidad;
    private int cantidadVertices;


    public Grafo(int n) {
        if (n <= 0) {
            throw new RuntimeException("La capacidad debe ser mayor a 0");
        }
        this.capacidad = n;
        this.adyacencia = new boolean[n][n]; // En Java, los boolean se inicializan en false
        this.etiquetas = new String[n];
        this.indices = new DiccionarioDinamico();
        this.cantidadVertices = 0;
    }


    public int cantidadVertices() {
        return this.cantidadVertices;
    }


    public void agregarVertice(String etiqueta) {
        if (this.cantidadVertices == this.capacidad) {
            throw new RuntimeException("agregarVertice(): Capacidad máxima alcanzada (" + capacidad + ")");
        }
        if (this.indices.existeClave(etiqueta)) {
            throw new RuntimeException("agregarVertice(): La etiqueta ya existe -> " + etiqueta);
        }
        int nuevoIndice = this.cantidadVertices;
        this.indices.definir(etiqueta, nuevoIndice);
        this.etiquetas[nuevoIndice] = etiqueta;
        this.cantidadVertices++;
    }


    public void agregarArista(String v1, String v2) {
        if (!indices.existeClave(v1) || !indices.existeClave(v2)) {
            throw new RuntimeException("agregarArista(): Alguno de los vértices no pertenece al grafo");
        }
        if (v1.equals(v2)) {
            throw new RuntimeException("agregarArista(): No se permiten bucles (aristas de un vértice a sí mismo)");
        }
        int i = (int) indices.obtener(v1);
        int j = (int) indices.obtener(v2);
        // Grafo no dirigido -> simetría
        adyacencia[i][j] = true;
        adyacencia[j][i] = true;
    }


    public boolean existeArista(String v1, String v2) {
        if (!indices.existeClave(v1) || !indices.existeClave(v2)) {
            throw new RuntimeException("existeArista(): Alguno de los vértices no pertenece al grafo");
        }
        int i = (int) indices.obtener(v1);
        int j = (int) indices.obtener(v2);
        return adyacencia[i][j];
    }


    public int[] vecinosPorIndice(int v) {
        if (v < 0 || v >= cantidadVertices) {
            throw new RuntimeException("Índice de vértice inválido: " + v);
        }

        int cantVecinos = 0;
        for (int j = 0; j < cantidadVertices; j++) {
            if (adyacencia[v][j]) {
                cantVecinos++;
            }
        }


        int[] resultado = new int[cantVecinos];
        int pos = 0;
        for (int j = 0; j < cantidadVertices; j++) {
            if (adyacencia[v][j]) {
                resultado[pos] = j;
                pos++;
            }
        }
        return resultado;
    }


    public String[] vecinos(String etiqueta) {
        if (!indices.existeClave(etiqueta)) {
            throw new RuntimeException("vecinos(): El vértice no existe -> " + etiqueta);
        }
        int indice = (int) indices.obtener(etiqueta);
        int[] indicesVecinos = vecinosPorIndice(indice);
        String[] nombresVecinos = new String[indicesVecinos.length];
        for (int i = 0; i < indicesVecinos.length; i++) {
            nombresVecinos[i] = etiquetas[indicesVecinos[i]];
        }
        return nombresVecinos;
    }


    public String etiquetaDe(int indice) {
        if (indice < 0 || indice >= cantidadVertices) {
            throw new RuntimeException("Índice fuera de rango");
        }
        return etiquetas[indice];
    }
    public int indiceDe(String etiqueta) {
        if (!indices.existeClave(etiqueta)) {
            throw new RuntimeException("La etiqueta no existe: " + etiqueta);
        }
        return (int) indices.obtener(etiqueta);
    }
}