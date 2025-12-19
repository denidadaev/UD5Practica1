package com.ieschabas;
/**ç
 * Creada la clase 10 que ordena las 10 mejores puntuaciones
 * @author Deni Dadaev
 * @version 1.0
 */

import java.util.Arrays;
public class ClasificacionHeroes {
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) { // Descendente
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;
        }
    }

    public static void main(String[] args) {
        int[] puntuacionHeroes = {450, 780, 320, 910, 650, 880, 520, 990, 610, 730};

        int[] copiaBubble = Arrays.copyOf(puntuacionHeroes, puntuacionHeroes.length);
        int[] copiaSelection = Arrays.copyOf(puntuacionHeroes, puntuacionHeroes.length);

        bubbleSort(copiaBubble);
        selectionSort(copiaSelection);

        System.out.println("Bubble Sort: " + Arrays.toString(copiaBubble));
        System.out.println("Selection Sort: " + Arrays.toString(copiaSelection));
    }
}

