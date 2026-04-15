class Estudiante {
    private String nombre;
    private int edad;

    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Ana", 20);
        e.setEdad(22);

        System.out.println("Edad: " + e.getEdad());
    }
}
