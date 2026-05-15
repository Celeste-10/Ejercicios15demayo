package ni.edu.uam.ListaEnlazada;

import java.util.LinkedList;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Ejercicio 1: Crear un LinkedList de números enteros y mostrar todos los elementos.
        LinkedList<Integer> numeros = new LinkedList<>();

        numeros.add(19);
        numeros.add(5);
        numeros.add(12);
        numeros.add(3);
        numeros.add(8);

        System.out.println("Elementos en el LinkedList:");
        for(int num: numeros){
            System.out.println(num);
        }
    }

}
