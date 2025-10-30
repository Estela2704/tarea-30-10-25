package Ejercicio;

public class Atleta {

    private String nombre;
    private String deporte;
    private int edad;

    public Atleta(String nombre, String deporte, int edad) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.edad = edad;
    }

    public void entrenar() {
        System.out.println(nombre + " está entrenando para " + deporte + "...");
    }

    public void competir() {
        System.out.println(nombre + " está compitiendo en " + deporte + "!");
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + " - Deporte: " + deporte + " - Edad: " + edad + " años");
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
