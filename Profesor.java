public class Profesor extends Persona {

    String materia;

    public Profesor(String nombre, int edad, String materia) {
        super(nombre, edad);
        this.materia = materia;
    }

    public void enseñar() {
        System.out.println(nombre + " enseña " + materia);
    }
}