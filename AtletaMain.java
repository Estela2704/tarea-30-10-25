package Ejercicio;

public class AtletaMain {
    public static void main(String[] args) {
        Atleta atleta = new Atleta("juan perez", "Atletismo", 30);
        atleta.mostrarInfo();
        atleta.entrenar();
        atleta.competir();
    }
}
