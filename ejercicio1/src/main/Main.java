
package main;


// Archivo: Coche.java
public class Main{
    // Atributos de la clase
    String marca;
    String modelo;
    int anio;

    // Constructor para inicializar los atributos
    public Main(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Método para mostrar la información del coche
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Anio: " + anio);
    }

    // Método main para probar la clase
    public static void main(String[] args) {
        // Creamos un objeto (instancia) de la clase Coche
      Main miCoche = new Main("Toyota", "Corolla", 2021);
        
        // Llamamos al método para mostrar su información
        miCoche.mostrarInfo();
    }
}

