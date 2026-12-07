package Grafos;

// Parte 3 - prueba de los recorridos
// Grafo de ejemplo: ciudades conectadas por rutas directas (no dirigido)
// Buenos Aires - Rosario, La Plata, Mar del Plata
// Rosario - Cordoba | Cordoba - Mendoza, Salta | La Plata - Mar del Plata
// Ushuaia no tiene rutas (queda aislada, se usa en la Parte 4)
public class MainParte3 {

    public static Grafo armarGrafoEjemplo() {
        Grafo g = new Grafo(8);
        g.agregarVertice("Buenos Aires");
        g.agregarVertice("Rosario");
        g.agregarVertice("La Plata");
        g.agregarVertice("Mar del Plata");
        g.agregarVertice("Córdoba");
        g.agregarVertice("Mendoza");
        g.agregarVertice("Salta");
        g.agregarVertice("Ushuaia");

        g.agregarArista("Buenos Aires", "Rosario");
        g.agregarArista("Buenos Aires", "La Plata");
        g.agregarArista("Buenos Aires", "Mar del Plata");
        g.agregarArista("La Plata", "Mar del Plata");
        g.agregarArista("Rosario", "Córdoba");
        g.agregarArista("Córdoba", "Mendoza");
        g.agregarArista("Córdoba", "Salta");
        return g;
    }

    public static void main(String[] args) {
        Grafo g = armarGrafoEjemplo();
        String origen = "Buenos Aires";

        System.out.println("=== Parte 3 - Recorridos desde " + origen + " ===");
        System.out.println("BFS            : " + Recorridos.mostrar(Recorridos.bfs(g, origen)));
        System.out.println("DFS recursivo  : " + Recorridos.mostrar(Recorridos.dfsRecursivo(g, origen)));
        System.out.println("DFS iterativo  : " + Recorridos.mostrar(Recorridos.dfsIterativo(g, origen)));
        System.out.println();
        System.out.println("Desde Ushuaia (vértice aislado):");
        System.out.println("BFS            : " + Recorridos.mostrar(Recorridos.bfs(g, "Ushuaia")));
    }
}
