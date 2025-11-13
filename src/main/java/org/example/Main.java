package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //spotify
        //Necesitamos registrar N canciones en la base de datos de Spotify
        //cada canción debe tener :
        //id
        //nombre
        //artista
        //duracion
        //genero
        //año de lanzamiento
        //clasificación edad

        //NECESIDADES (Intentar no pasarme de 50 Líneas de código)
        //
        Scanner pedirDato=new Scanner(System.in);
        ArrayList<HashMap<String,Object>>canciones=new ArrayList<>();
        HashMap<String,Object>cancion=new HashMap<>();

        while(true){


            System.out.print("Digita el nombre de la cancion: ");
            cancion.put("nombre", pedirDato.nextLine());

            System.out.print("Digita el artista de la cancion: ");
            cancion.put("artista",pedirDato.nextLine());

            System.out.print("Digita el genero de la cancion: ");
            cancion.put("genero", pedirDato.nextLine());

            System.out.print("Digita el año de lanzamiento de la cancion: ");
            cancion.put("añoLanzamiento", pedirDato.nextLine());

            System.out.print("Digita la clasificaciòn de edad de la cancion: ");
            cancion.put("clasificacionEdad", pedirDato.nextLine());

            System.out.print("Digita el id de la cancion: " );
            cancion.put("id", pedirDato.nextInt());

            System.out.print("Digita la duraciòn de la cancion en minutos: ");
            cancion.put("duracion", pedirDato.nextDouble());

            pedirDato.nextLine();
/*
        //Prueba en progreso
            if (pedirDato.nextInt()==0){
                System.out.println("Ingresa nuevamente un ID válido");
                break;
            }
*/




        }




    }
}