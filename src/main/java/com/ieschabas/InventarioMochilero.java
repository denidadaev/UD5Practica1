package com.ieschabas;
/**
 * Creada la clase 1 que ddeclara un array de tipo entero llamado puntosDano e inicializa simultáneamente con los siguientes valores de daño: 15, 8, 22, 11, 30.
 * @author Deni Dadaev
 * @version 1.0
 */
public class InventarioMochilero {
    public static void main(String[] args) {
        // Sintaxis concisa: el tamaño se deduce automáticamente
        int[] puntosDano = {15, 8, 22, 11, 30};

        // Para verificar
        for (int dano : puntosDano) {
            System.out.println(dano);
        }
    }
}
