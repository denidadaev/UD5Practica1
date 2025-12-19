package com.ieschabas;

/**
 * Creada la clase 9 que saca la mayor calificación de un alumno, representado como una fila, mientras que las columnas representan el módulo
 * @author Deni Dadaev
 * @version 1.0
 */
public class MóduloMejorRendimiento {
    public static int notaMaximaAlumno(int[][] calificaciones, int alumno) {
        int max = calificaciones[alumno][0];
        for (int j = 1; j < calificaciones[alumno].length; j++) {
            if (calificaciones[alumno][j] > max) {
                max = calificaciones[alumno][j];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] calificacionesTrimestrales = {
                {7, 8, 6, 9},  // Alumno 0
                {5, 7, 8, 6},  // Alumno 1
                {9, 10, 8, 7}  // Alumno 2 ← buscamos aquí
        };

        int mejorNota = notaMaximaAlumno(calificacionesTrimestrales, 2);
        System.out.println("La nota máxima del alumno 2 es: " + mejorNota);
        // Salida: 10
    }
}
