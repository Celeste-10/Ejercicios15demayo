package ni.edu.uam.ListaEnlazada;

import java.util.LinkedList;

public class Ejercicio2 {
    public static void main(String[] args) {
        //Ejercicio 2: Crear un LinkedList de nombres y agregar un nombre al inicio y otro al final

        LinkedList<String> nombres = new LinkedList<>();

        nombres.add("Juan");
        nombres.add("Marta");

        nombres.addFirst("Carlos");
        nombres.addLast("Ana");

        System.out.println("Lista de nombres:");
        for(String nombre: nombres){
            System.out.println(nombre);
        }
    }

}
