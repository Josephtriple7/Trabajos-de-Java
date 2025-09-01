import models.Libro;
public class Main {

    public static void main(String[] args) {
        Libro miLibro = new Libro("Terremoto 2012", "Mathieu Grey", 400);
        System.out.println(miLibro.obtenerdescripcion());
    }
}
