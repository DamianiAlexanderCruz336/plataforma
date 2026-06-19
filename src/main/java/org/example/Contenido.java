package org.example;

public abstract class  Contenido {
    private String titulo;
    private String genero;
    private double duracion;

    public Contenido(){

    }

    public Contenido(String titulo, String genero, double duracion) {

        setTitulo(titulo);
        setGenero(genero);
        setDuracion(duracion);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public abstract String reproducir();

    @Override
    public String toString() {
        return "Contenido" +
                "titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion +
                '}';
    }

}