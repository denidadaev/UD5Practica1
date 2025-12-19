package com.ieschabas;

/**
 * Creada la clase 4 que devuelve el nivel en el que se encuentra el número 99
 * @author Deni Dadaev
 * @version 1.0
 */
public class NivelSecreto {
    public static int buscarNivelSecreto(int[] codigosNivel) {
        for (int i = 0; i < codigosNivel.length; i++) {
            if (codigosNivel[i] == 99) {
                return i; // Devuelve la posición donde encontró el 99
            }
        }
        return -1; // No encontrado
    }

    public static void main(String[] args) {
        int[] codigosNivel = {45, 23, 67, 89, 12, 34, 99, 56, 78, 91};
        // El 99 está en la posición 6 (índice 6), pero probaremos con posición 7
        int[] ejemploPos7 = {10, 20, 30, 40, 50, 60, 70, 99, 80, 90};

        int posicion = buscarNivelSecreto(ejemploPos7);
        if (posicion != -1) {
            System.out.println("El código 99 se encontró en la posición: " + posicion);
        } else {
            System.out.println("El código 99 no existe en el array.");
        }
        // Salida esperada: El código 99 se encontró en la posición: 7
    }
}