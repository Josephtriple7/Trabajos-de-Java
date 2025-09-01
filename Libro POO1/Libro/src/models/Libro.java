package models;

public class Libro {
    // Atributos
    private String titulo;
    private String autor;
    private int numPaginas;
    // Constructor
    public Libro(String titulo, String autor, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
    }
    // Metodo para obtener la descripción del libro
    public String obtenerdescripcion() {
        return "Titulo: " + titulo + "\nAutor: " + autor + "\nNumero de paginas: " + numPaginas;
    }
}
