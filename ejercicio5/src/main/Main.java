
package main;

// Archivo: Libro.java
public class Main {
    String titulo;
    String autor;
    int numeroDePaginas;

    public Main(String titulo, String autor, int numeroDePaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroDePaginas = numeroDePaginas;
    }

    // Método para mostrar un resumen
    public void mostrarResumen() {
        System.out.println("'" + titulo + "', escrito por " + autor + ", tiene " + numeroDePaginas + " páginas.");
    }

    public static void main(String[] args) {
        Main miLibro = new Main("Cien Años de Soledad", "Gabriel García Márquez", 496);
        miLibro.mostrarResumen();
    }
}
