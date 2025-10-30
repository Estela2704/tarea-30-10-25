package Ejercicio;

public class Pelicula {
    
    private String titulo;
    private String director;
    private int duracion; // en minutos
    
    public Pelicula(String titulo, String director, int duracion) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
    }


    public void reproducir() {
        System.out.println(titulo + " está reproduciéndose...");
    }

    public void pausar() {
        System.out.println(titulo + " ha sido pausada.");
    }

    public void mostrarInfo() {
        System.out.println("Título: " + titulo + " - Director: " + director + " - Duración: " + duracion + " min");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}
