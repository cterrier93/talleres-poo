class Carro {
    String marca;
    String modelo;
    static int contadorCarros = 0;

    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        contadorCarros++;
    }

    public static void mostrarCantidadCarros() {
        System.out.println("Cantidad de carros: " + contadorCarros);
    }
}

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro("Toyota", "Corolla");
        Carro c2 = new Carro("Mazda", "3");

        Carro.mostrarCantidadCarros();
    }
}
