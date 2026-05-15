package ni.edu.uam.ArrayList;

import java.util.ArrayList;

public class Ejercicio2 {
    public static void main(String[] args) {
        //Ejercicio 2: Crear un ArrayList de nombres de estudiantes. Eliminar un nombre y mostrar la lista actualizada.
        ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Juan");
        estudiantes.add("Marta");
        estudiantes.add("Carlos");
        estudiantes.add("Ana");
        estudiantes.add("Luis");

        System.out.println("Lista de estudiantes antes de eliminar:");
        for(String estudiante: estudiantes){
            System.out.println(estudiante);
        }

        estudiantes.remove("Luis");
        System.out.println("\nLista de estudiantes actualizada:");
        for(String estudiante: estudiantes){
            System.out.println(estudiante);
        }

    }
}
