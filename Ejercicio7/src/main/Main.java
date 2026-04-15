
package main;

// Archivo: Producto.java
public class Main {
    String nombre;
    double precio;
    final double IVA = 0.21; // Usamos 'final' para definir una constante

    public Main(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método para calcular el precio final con IVA
    public double calcularPrecioFinal() {
        double impuesto = precio * IVA;
        return precio + impuesto;
    }

    public static void main(String[] args) {
       Main miProducto = new Main("Laptop", 1200.50);
        
        System.out.println("El precio final de la " + miProducto.nombre + " es: $" + miProducto.calcularPrecioFinal());
    }
}
