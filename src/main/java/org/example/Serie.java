package org.example;

public class Serie extends Contenido{
    private int numeroTemporadas;

    public Serie(){

    }

    public Serie(String titulo, String genero, double duracion, int numeroTemporadas) {
        super(titulo, genero, duracion);
        setNumeroTemporadas(numeroTemporadas);
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }


    @Override
    public String reproducir() {
        return "Reproduciendo serie";
    }

    @Override
    public String toString() {
        return "--------------SERIE---------------"+"\n"+
                "Titulo: "+getTitulo()+"\n"+
                "Genero: "+getGenero()+"\n"+
                "Duración: "+getDuracion()+"\n"+
                "Temporadas: "+getNumeroTemporadas();
    }
}
