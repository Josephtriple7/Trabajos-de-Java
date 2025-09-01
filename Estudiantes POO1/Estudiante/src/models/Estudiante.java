package models;

public class Estudiante {
    // Atributos
    private String nombre;
    private String matricula;
    private double promedio;

    // Constructor
    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    // Metodo para verificar si aprobo
    public void verificarAprobacion() {
        if (promedio >= 70) {
            System.out.println(nombre + " aprobo.");
        } else {
            System.out.println(nombre + " no aprobo.");
        }
    }

}
