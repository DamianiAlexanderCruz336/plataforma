package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    static int menu = 0;
    static int spp = 0;
    static int sN = 0;
    static int sN2 = 0;
    static int spp2 = 0;
    static Pelicula multimedia1 = null;
    static Serie multimedia2 = null;
    static Podcast multimedia3 = null;
    static ArrayList<Contenido> multimedias = new ArrayList<Contenido>();
    static void nuevaPelicula() throws IOException {
        multimedia1 = new Pelicula("Choster","Terror", 2.00,"Guillermo del toro");
        multimedias.add(multimedia1);
    }
    static void nuevaSerie() throws IOException {
        multimedia2 = new Serie("Vikings","Accion",1.00,8);
        multimedias.add(multimedia2);

    }

    static void nuevoPodcast(){
        multimedia3 = new Podcast("PodcastChostomo","Comedia",00.30,"Jairo");
        multimedias.add(multimedia3);
    }


    static void imprimirPelicula() {
        if (multimedia1 == null){
            System.out.println("Primero ingresa una película");
        }else{
            System.out.println(multimedia1);
        }
    }
    static void imprimirSerie() {
        if (multimedia2 == null){
            System.out.println("Primero ingresa una serie");
        }else{
            System.out.println(multimedia2);
        }
    }
    static void imprimirPodcast() {
        if (multimedia3 == null){
            System.out.println("Primero ingresa un podcast");
        }else{
            System.out.println(multimedia3);
        }
    }

    static void reproducirMultimedia() throws IOException {
        for (Contenido cont : multimedias) {
            System.out.println(cont.getTitulo());
            cont.reproducir();
        }
    }

    static void menu () throws IOException {
        BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
        while (menu != 7){
            System.out.println("1. Registrar pelicula");
            System.out.println("2. Registrar serie");
            System.out.println("3. Registrar podcast");
            System.out.println("4. Mostrar todo el contenido registrado");
            System.out.println("5. Mostrar datos de la clase padre");
            System.out.println("6. Mostrar datos particulares");
            System.out.println("7. Salir");
            menu = Integer.parseInt(leer.readLine());
            if (menu == 1){
                System.out.println("Pelicula registrada");
                nuevaPelicula();
            }
            else if(menu == 2){
                System.out.println("Serie Registrada");
                nuevaSerie();
            } else if (menu == 3) {
                System.out.println("Podcast Registrado");
                nuevoPodcast();
            }
            else if (menu == 4){
                while (spp != 4) {
                    System.out.println("¿Qué contenido quieres mostrar?");
                    System.out.println(""" 
                            1.- Pelicula 
                            2.- Serie 
                            3.- Podcast 
                            4.- Cerrar 
                            """);
                    spp = Integer.parseInt(leer.readLine());

                    if (spp == 1) {
                        imprimirPelicula();
                        System.out.println("¿Quieres saber la duración de la película?");
                                System.out.println(""" 
                                1.- Si 
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());
                        while (sN != 2){
                            if(sN == 1){

                                System.out.println(multimedia1.getDuracion()+ "horas");
                                break;
                            }else{
                                System.out.println("Elige una opción válida");
                                break;
                            }
                        }
                    } else if (spp == 2) {
                        imprimirSerie();
                        System.out.println("¿Quieres saber la duración de la serie?");
                                System.out.println(""" 
                                1.- Si 
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());

                        while (sN != 2){
                            if(sN == 1){

                                System.out.println(multimedia2.getDuracion()+ " horas");
                                break;
                            }else{
                                System.out.println("Elige una opción válida");
                                break;
                            }
                        }
                        System.out.println("¿Quieres saber cuántas temporadas tiene la serie?");
                                System.out.println(""" 
                                1.- Si 
                                2.- No""");
                        sN2 = Integer.parseInt(leer.readLine());

                        while (sN!=2){
                            if (sN2 == 1){
                                System.out.println("Temporadas "+
                                        multimedia2.getNumeroTemporadas());
                                break;
                            }
                        }
                    } else if (spp == 3) {
                        imprimirPodcast();
                        System.out.println("¿Quieres saber la duración del podcast?");
                                System.out.println(""" 
                                1.- Si 
                                2.- No""");
                        sN = Integer.parseInt(leer.readLine());

                        while (sN != 2){
                            if(sN == 1){

                                System.out.println(multimedia3.getDuracion()+ " horas");
                                break;
                            }else{
                                System.out.println("Elige una opción válida");
                                break;
                            }
                        }
                    }
                }
            } else if (menu==5) {

                System.out.println("Datos de la clase padre: "+
                        "titulo(s): " + multimedia1.getTitulo()+ "\n" +
                        multimedia2.getTitulo()+"\n"+ multimedia3.getTitulo());
                System.out.println(" "+ "Generos: " +
                        multimedia1.getGenero()+ "\n" + multimedia2.getGenero()+"\n"+
                        multimedia3.getGenero());
                System.out.println(" "+ "titulo(s): " +
                        multimedia1.getDuracion()+ "\n" + multimedia2.getDuracion()+"\n"+
                        multimedia3.getDuracion());

            } else if (menu== 6) {

                while (spp2 != 4){
                    System.out.println(""" 
                        ¿De cuál quieres ver los datos particulares? 
                        1.- Pelicula 
                        2.- Serie 
                        3.- Podcast 
                        4.- cerrar""");
                    spp2 = Integer.parseInt(leer.readLine());
                    if (spp2 == 1){
                        System.out.println("Director "+
                                multimedia1.getDirector());
                        break;
                    } else if (spp2 == 2) {
                        System.out.println("Número de temporadas: "+
                                multimedia2.getNumeroTemporadas());
                        break;
                    } else if (spp2 == 3) {
                        System.out.println("Nombre del presentador "+
                                multimedia3.getNombrePresentador());
                        break;
                    }
                }


            } else{
                System.out.println("Elige una opción válida");
            }
        }
    }
    static void main() throws IOException {
        menu();
    }
}



