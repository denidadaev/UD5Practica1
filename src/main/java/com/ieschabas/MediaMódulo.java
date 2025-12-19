package com.ieschabas;

/**
 * Creada la clase 3, que devuelve la medi de 6 calificaciones
 * @author Deni Dadaev
 * @version 1.0
 */
public class MediaMódulo {
    public static double calcularMedia(double[] notas) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return suma / notas.length;
    }

    public static void main(String[] args) {
        double[] calificaciones = {7.5, 8.0, 6.5, 9.0, 5.5, 8.5};
        double media = calcularMedia(calificaciones);
        System.out.printf("Media de las calificaciones: %.2f%n", media);
    }
}
