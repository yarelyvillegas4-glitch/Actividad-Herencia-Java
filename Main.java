public class Main {

    public static void main(String[] args) {

        Estudiante est1 = new Estudiante("Ana", 20, "Ingeniería");
        Profesor prof1 = new Profesor("Carlos", 45, "Matemáticas");

        est1.mostrarDatos();
        est1.estudiar();

        System.out.println();

        prof1.mostrarDatos();
        prof1.enseñar();
    }
}