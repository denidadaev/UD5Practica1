package com.ieschabas;

/**
 * Creada la clase 8 que registra la puntuación de 3 equipos
 * @author Deni Dadaev
 * @version 1.0
 */
public class PuntuacionesIrregulares {
    public static void mostrarPuntuaciones(int[][] puntuacionesEquipo) {
        System.out.println("Número de equipos (filas): " + puntuacionesEquipo.length);
        for (int i = 0; i < puntuacionesEquipo.length; i++) {
            System.out.println("Equipo " + i + " tiene " + puntuacionesEquipo[i].length + " miembros:");
            for (int j = 0; j < puntuacionesEquipo[i].length; j++) {
                System.out.print(puntuacionesEquipo[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] puntuacionesEquipo = {
                {80, 75, 90, 85},       // Equipo 0: 4 miembros
                {70, 88, 92, 76, 81},   // Equipo 1: 5 miembros
                {95, 87}                // Equipo 2: 2 miembros
        };

        mostrarPuntuaciones(puntuacionesEquipo);
    }
}
