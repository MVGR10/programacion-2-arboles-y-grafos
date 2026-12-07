
package Arboles;

public class PruebaParte3 {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();

        // Valores indicados en el enunciado
        int[] valores = {50, 30, 70, 20, 40, 60, 80, 10, 25, 65, 90};

        // Insertar los valores en el arbol
        for (int i = 0; i < valores.length; i++) {
            arbol.insertar(valores[i]);
        }

        // Recorrido Inorder
        System.out.println("INORDER:");
        arbol.inorder();

        // Recorrido Preorder
        System.out.println("PREORDER:");
        arbol.preorder();

        // Recorrido Postorder
        System.out.println("POSTORDER:");
        arbol.postorder();

        // Recorrido por niveles
        System.out.println("RECORRIDO POR NIVELES:");
        arbol.recorridoPorNiveles();
    }
}
