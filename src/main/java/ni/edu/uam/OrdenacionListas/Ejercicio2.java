package ni.edu.uam.OrdenacionListas;

import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio2 {
    public static void main(String[] args) {
        //Ejercicio 2: Crear una lista de nombres y ordenarlos alfabéticamente.
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Carlos");
        nombres.add("Ana");
        nombres.add("Juan");
        nombres.add("Marta");
        nombres.add("Luis");

        System.out.println("Nombres antes de ordenar:");
        for(String nombre: nombres){
            System.out.println(nombre);
        }

        Collections.sort(nombres);
        System.out.println("\nNombres después de ordenar:");
        for(String nombre: nombres){
            System.out.println(nombre);
        }
    }
}
