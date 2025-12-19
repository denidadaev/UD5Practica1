package com.ieschabas;

/**
 * Creada la clase 6 que representa mi horario semanal de clases
 * @author Deni Dadaev
 * @version 1.0
 */
public class MatrizHorarios {
    public static void main(String[] args) {
        // 5 filas (Lunes a Viernes), 6 columnas (horas/módulos)
        String[][] horarioDAM = new String[5][6];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        // Lunes
        horarioDAM[0][0] = "Sistemas";
        horarioDAM[0][1] = "sistemas";
        horarioDAM[0][2] = "Programación";
        horarioDAM[0][3] = "Bases de Datos";
        horarioDAM[0][4] = "Bases de Datos";
        horarioDAM[0][5] = "Entornos de desarrollo";

        // Martes
        horarioDAM[1][0] = "Lenguajes de Marcas";
        horarioDAM[1][1] = "Lenguajes de Marcas";
        horarioDAM[1][2] = "IPO";
        horarioDAM[1][3] = "IPO";
        horarioDAM[1][4] = "Proyecto intermodular";
        horarioDAM[1][5] = "Programación";
        horarioDAM[1][6] = "Programación";

        // Miércoles
        horarioDAM[2][0] = "Programación";
        horarioDAM[2][1] = "Programación";
        horarioDAM[2][2] = "Programación";
        horarioDAM[2][3] = "Bases de Datos";
        horarioDAM[2][4] = "IPO";
        horarioDAM[2][5] = "Sistemas";
        horarioDAM[2][6] = "Sistemas";

        // Jueves
        horarioDAM[3][0] = "Bases de Datos";
        horarioDAM[3][1] = "Bases de Datos";
        horarioDAM[3][2] = "Sistemas";
        horarioDAM[3][3] = "Entornos de desarrollo";
        horarioDAM[3][4] = "Entornos de desarrollo";
        horarioDAM[3][5] = "Programación";

        // Viernes
        horarioDAM[4][0] = "Programación";
        horarioDAM[4][1] = "Programación";
        horarioDAM[4][2] = "Lenguajes de Marcas";
        horarioDAM[4][3] = "Inglés";
        horarioDAM[4][4] = "Inglés";


        // Mostrar horario
        System.out.println("Horario DAM:");
        for (int i = 0; i < horarioDAM.length; i++) {
            System.out.print(dias[i] + ": ");
            for (int j = 0; j < horarioDAM[i].length; j++) {
                String modulo = (horarioDAM[i][j] == null) ? "-" : horarioDAM[i][j];
                System.out.print(modulo + "");
            }
            System.out.println();
        }
    }
}
