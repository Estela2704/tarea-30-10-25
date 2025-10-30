package Ejercicio;

public class PeliculaMain {
    public static void main(String[] args) {
        Pelicula peli = new Pelicula("conjuro2", "maria perez", 148);
        peli.mostrarInfo();
        peli.reproducir();
        peli.pausar();
    }
}
