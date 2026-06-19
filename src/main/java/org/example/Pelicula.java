package org.example;

public class Pelicula extends Contenido{
    private String director;

    public Pelicula(){

    }

    public Pelicula(String titulo, String genero, double duracion, String director) {
        super(titulo, genero, duracion);
        setDirector(director);
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String reproducir() {
        return "Reproduciendo pelicula";
    }

    @Override
    public String toString() {
        return "--------------PELICULA---------------"+"\n"+
                "Titulo: "+getTitulo()+"\n"+
                "Genero: "+getGenero()+"\n"+
                "Duración: "+getDuracion()+"\n"+
                "Director: "+getDirector();
    }

}
