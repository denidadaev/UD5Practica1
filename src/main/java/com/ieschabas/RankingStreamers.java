package com.ieschabas;

/**
 * Creada la clase 2, que imprime el nombre del 4to streamer, y modifica el nickname del primero
 * @author Deni Dadaev
 * @version 1.0
 */
public class RankingStreamers {
    public static void main(String[] args) {
        String[] topStreamers = {"GamerX", "ProPlayer", "EliteStreamer", "NinjaGamer"};

        //Acceso al elemento en posición 3 (índice 3)
        System.out.println("Cuarto streamer: " + topStreamers[3]); // Imprime NinjaGamer

        // Modificar el primer streamer (índice 0)
        topStreamers[0] = "MegaProGamer";
        System.out.println("Nuevo primer streamer: " + topStreamers[0]); // Imprime MegaProGamer
    }
}
