package com.aluracursos.radioalura.modelos;

public class MisFavs {

    public void incluye(Audio audio){
        if(audio.getClasificacion() >= 8){
            System.out.println(audio.getTitulo() +  ", es uno de los favs del momento");
        } else {
            System.out.println(audio.getTitulo() +  ", otro de los favs");
        }
    }
}
