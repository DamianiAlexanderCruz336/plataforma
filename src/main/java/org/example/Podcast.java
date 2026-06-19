package org.example;

public class Podcast extends Contenido{
    private String nombrePresentador;

    public Podcast(){

    }

    public Podcast(String titulo, String genero, double duracion, String nombrePresentador) {
        super(titulo, genero, duracion);
        setNombrePresentador(nombrePresentador);
    }

    public String getNombrePresentador() {
        return nombrePresentador;
    }

    public void setNombrePresentador(String nombrePresentador) {
        this.nombrePresentador = nombrePresentador;
    }


    @Override
    public String reproducir() {
        return "Reproduciendo podcast";
    }

    @Override
    public String toString() {
        return "--------------PODCAST---------------"+"\n"+
                "Titulo: "+getTitulo()+"\n"+
                "Genero: "+getGenero()+"\n"+
                "Duración: "+getDuracion()+"\n"+
                "Presentador: "+getNombrePresentador();
    }

}
