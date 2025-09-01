import models.Estudiante;
public class main {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Carlos Belcast", "43435", 85);
        estudiante.verificarAprobacion();
    }
}
