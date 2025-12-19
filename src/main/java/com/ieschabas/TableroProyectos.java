package com.ieschabas;

/**
 * Creada la clase 7 que inicializa los elementos de la fila 0 y de la fila 3 con el valor double 10.0
 * @author Deni Dadaev
 * @version 1.0
 */
public class TableroProyectos {
    public static void inicializarFilaYColumna(double[][] matriz) {
        // Inicializar fila 0
        for (int j = 0; j < matriz[0].length; j++) {
            matriz[0][j] = 10.0;
        }
        // Inicializar columna 3
        for (int i = 0; i < matriz.length; i++) {
            matriz[i][3] = 10.0;
        }
    }

    public static void mostrarMatriz(double[][] matriz) {
        for (double[] fila : matriz) {
            for (double valor : fila) {
                System.out.printf("%.1f\t", valor);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        double[][] matrizRecursos = new double[4][4];
        // Inicializar toda la matriz a 0 para ver el efecto
        inicializarFilaYColumna(matrizRecursos);

        System.out.println("Matriz después de inicializar fila 0 y columna 3:");
        mostrarMatriz(matrizRecursos);
    }
}
