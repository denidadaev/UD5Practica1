package com.ieschabas;
/**
 * Creada la clase 5 que elimina la tarea que se encuentra en la posición 2.
 * @author Deni Dadaev
 * @version 1.0
 */

import java.util.Arrays;

public class BugLista  {
    public static String[] eliminarTarea(String[] tareasPendientes, int posicion) {
        if (posicion < 0 || posicion >= tareasPendientes.length) {
            return tareasPendientes; // Posición inválida
        }
        String[] nuevoArray = new String[tareasPendientes.length - 1];
        // Copiar elementos antes de la posición
        for (int i = 0; i < posicion; i++) {
            nuevoArray[i] = tareasPendientes[i];
        }
        // Copiar elementos después de la posición (desplazando)
        for (int i = posicion + 1; i < tareasPendientes.length; i++) {
            nuevoArray[i - 1] = tareasPendientes[i];
        }
        return nuevoArray;
    }

    public static void main(String[] args) {
        String[] tareasPendientes = {"Estudiar", "Gym", "Programar", "Compras", "Dormir"};
        System.out.println("Original: " + Arrays.toString(tareasPendientes));

        tareasPendientes = eliminarTarea(tareasPendientes, 2); // Eliminar posición 2 ("Programar")
        System.out.println("Después de eliminar: " + Arrays.toString(tareasPendientes));
    }
}
