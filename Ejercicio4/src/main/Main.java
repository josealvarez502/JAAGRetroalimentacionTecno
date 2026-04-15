
package main;
// Archivo: Estudiante.java
public class Main {
    String nombre;
    double calificacion;

    public Main(String nombre, double calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    // Método que determina si el estudiante aprobó
    public String obtenerEstado() {
        if (calificacion >= 6.0) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public static void main(String[] args) {
        Main estudiante1 = new Main("Ana", 8.5);
        Main estudiante2 = new Main("Luis", 4.9);

        System.out.println("El estado de " + estudiante1.nombre + " es: " + estudiante1.obtenerEstado());
        System.out.println("El estado de " + estudiante2.nombre + " es: " + estudiante2.obtenerEstado());
    }
}


