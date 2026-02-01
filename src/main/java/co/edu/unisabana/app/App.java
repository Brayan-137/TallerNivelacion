package co.edu.unisabana.app;

import co.edu.unisabana.app.modelo.Estudiante;

public class App {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Juan", 21);
        estudiante.imprimir();
    }
}