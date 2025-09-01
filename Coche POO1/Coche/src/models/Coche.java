package models;

public class Coche {
    // Atributos
    private String marca;
    private String modelo;
    private int year;

    // Constructor
    public Coche(String marca, String modelo, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
    }

    // Metodo mostrarInfo
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + year);
    }

}
