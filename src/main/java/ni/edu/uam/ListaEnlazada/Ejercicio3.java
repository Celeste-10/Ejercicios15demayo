package ni.edu.uam.ListaEnlazada;

import java.util.LinkedList;

public class Ejercicio3 {
    public static void main(String[] args) {
        //Ejercicio 3: Crear un LinkedList de productos y eliminar un producto específico.

        LinkedList<String> productos = new LinkedList<>();

        productos.add("Laptop");
        productos.add("Smartphone");
        productos.add("Tablet");
        productos.add("Monitor");
        productos.add("Teclado");

        System.out.println("Lista de productos antes de eliminar:");
        for(String producto: productos){
            System.out.println(producto);
        }

        productos.remove("Tablet");
        System.out.println("\nLista de productos después de eliminar 'Tablet':");
        for(String producto: productos){
            System.out.println(producto);
        }

    }
}
