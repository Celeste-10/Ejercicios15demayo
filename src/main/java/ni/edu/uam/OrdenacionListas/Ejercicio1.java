package ni.edu.uam.OrdenacionListas;

import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Ejercicio 1: Crear un ArrayList con 5 numeros y ordenarlos de menor a mayor.
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(19);
        numeros.add(5);
        numeros.add(12);
        numeros.add(3);
        numeros.add(8);

        System.out.println("Elementos en el ArrayList antes de ordenar:");
        for(int num: numeros){
            System.out.println(num);
        }

        Collections.sort(numeros);
        System.out.println("\nElementos en el ArrayList después de ordenar:");
        for(int num: numeros){
            System.out.println(num);
        }
    }
}
