
package main;

// Archivo: Circulo.java
public class Main{
    // Atributo
    double radio;

    // Constructor
    public Main(double radio) {
        this.radio = radio;
    }

    // Método para calcular el área
    public double calcularArea() {
        // Math.PI es una constante de Java para el valor de Pi
        return Math.PI * radio * radio;
    }

    // Método para calcular el perímetro
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Main miCirculo = new Main(5.0);
        
        System.out.println("Área del círculo: " + miCirculo.calcularArea());
        System.out.println("Perímetro del círculo: " + miCirculo.calcularPerimetro());
    }
}


