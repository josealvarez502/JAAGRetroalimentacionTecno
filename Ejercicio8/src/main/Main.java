
package main;

// Archivo: Pelicula.java
public class Main {
    String titulo;
    String director;
    String genero;

    public Main(String titulo, String director, String genero) {
        this.titulo = titulo;
        this.director = director;
        this.genero = genero;
    }

    // Método para mostrar la ficha técnica
    public void mostrarFicha() {
        System.out.println("----- Ficha Técnica -----");
        System.out.println("Título: " + titulo);
        System.out.println("Director: " + director);
        System.out.println("Género: " + genero);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
       Main miPelicula = new Main("Pulp Fiction", "Quentin Tarantino", "Crimen/Drama");
        miPelicula.mostrarFicha();
    }
}
