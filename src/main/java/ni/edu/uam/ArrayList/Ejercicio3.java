package ni.edu.uam.ArrayList;

import javax.swing.*;
import java.util.ArrayList;

public class Ejercicio3 {
    public static void main(String[] args) {
        //Ejercicio 3: Crea un programa que permita almacenar productos en un ArrayList y mostrar cuantos productos hay registrados
        ArrayList<String> productos = new ArrayList<>();

        String menu= "1. Agregar productos\n2. Mostrar cantidad de productos\n3. Salir";
        String producto, opcion="0";

        do{
            opcion= JOptionPane.showInputDialog(null, menu);

            switch (opcion){
                case "1" -> {
                    producto = JOptionPane.showInputDialog(null, "Ingrese el nombre del producto:");
                    productos.add(producto);
                    JOptionPane.showMessageDialog(null, "Producto agregado: " + producto);
                }
                case "2" -> {
                    int cantidad = productos.size();
                    JOptionPane.showMessageDialog(null, "Cantidad de productos registrados: " + cantidad);
                }
                case "3" -> JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Por favor, seleccione una opción del menú.");
            }
        }while(!opcion.equals("3"));

    }
}
