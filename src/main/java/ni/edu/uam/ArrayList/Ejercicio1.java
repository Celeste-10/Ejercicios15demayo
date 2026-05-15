package ni.edu.uam.ArrayList;

import java.util.ArrayList;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Ejercicio1: Crear un ArrayList de números enteros y agregar 5 números. Luego mostrar todos los elementos.
        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(10);
        numeros.add(12);
        numeros.add(2);
        numeros.add(18);
        numeros.add(5);

        System.out.println("Elementos en el ArrayList:");
        for(int num: numeros){
            System.out.println(num);
        }
    }
}
