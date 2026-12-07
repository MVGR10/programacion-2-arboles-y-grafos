package Grafos;

// Parte 4 - prueba de los métodos
// Grafo base de ejemplo (Parte 3): Buenos Aires, Rosario, La Plata, Mar del Plata, Córdoba, Mendoza, Salta.
// Agregado para Parte 4: Ushuaia (vértice sin aristas para probar desconexión y componentes conexas).
public class MainParte4 {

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

        // Aristas originales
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

        System.out.println("=== Parte 4 - Métodos adicionales ===");
        System.out.println();

        System.out.println("1. estánConectados:");

        System.out.println("   ¿Buenos Aires y Salta? -> " + EjerciciosGrafos.estanConectados(g, "Buenos Aires", "Salta"));

        System.out.println("   ¿Rosario y Ushuaia? -> " + EjerciciosGrafos.estanConectados(g, "Rosario", "Ushuaia"));
        System.out.println();

        System.out.println("2. componentesConexas:");

        System.out.println("   Cantidad de componentes: " + EjerciciosGrafos.componentesConexas(g));
        System.out.println();

        System.out.println("3. caminoMasCorto:");

        System.out.println("   Buenos Aires -> Salta: " + EjerciciosGrafos.caminoMasCorto(g, "Buenos Aires", "Salta") + " aristas");

        System.out.println("   Buenos Aires -> Mar del Plata: " + EjerciciosGrafos.caminoMasCorto(g, "Buenos Aires", "Mar del Plata") + " aristas");

        System.out.println("   Mendoza -> Ushuaia: " + EjerciciosGrafos.caminoMasCorto(g, "Mendoza", "Ushuaia") + " (sin camino)");
    }
}