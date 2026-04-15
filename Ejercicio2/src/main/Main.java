
package main;
// Archivo: Rectangulo.java
public class Main {
    // Atributos
    double ancho;
    double alto;

    // Constructor
    public Main(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    // Método para calcular el área
    public double calcularArea() {
        return ancho * alto;
    }

    public static void main(String[] args) {
        // Creamos un objeto Rectangulo
        Main miRectangulo = new Main(10.5, 5.2);
        
        // Calculamos y mostramos el área
        double area = miRectangulo.calcularArea();
        System.out.println("El área del rectángulo es: " + area); // Salida: 54.6
    }
}

