package ni.edu.uam.OrdenacionListas;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;

public class Ejercicio3 {
    public static void main(String[] args) {
        //Ejercicio 3: Crear un programa que ordene numeros de forma descendente.
        ArrayList<String> numeros = new ArrayList<>();

        String menu= "1. Agregar numeros\n2. Ordenar numeros\n3. Salir";
        String numero, opcion="0";

        do{
            opcion= JOptionPane.showInputDialog(null, menu);

            switch (opcion){
                case "1" -> {
                    numero=JOptionPane.showInputDialog(null, "Ingrese un numero:");
                    numeros.add(numero);
                    JOptionPane.showMessageDialog(null, "Numero agregado: " + numero);
                }
                case "2" -> {
                    Collections.sort(numeros, Collections.reverseOrder());
                    JOptionPane.showMessageDialog(null, "Numeros ordenados de forma descendente:\n" + String.join("\n", numeros));
                }
                case "3" -> JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Por favor, seleccione una opción del menú.");
            }
        }while(!opcion.equals("3"));

    }
}
