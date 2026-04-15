
package main;

// Archivo: Mascota.java
public class Main {
    String nombre;
    String tipo;

    public Main(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    // Método que simula el sonido de la mascota
    public void hacerSonido() {
        // Usamos equalsIgnoreCase para comparar strings sin importar mayúsculas/minúsculas
        if (tipo.equalsIgnoreCase("Perro")) {
            System.out.println(nombre + " dice: Guau guau!");
        } else if (tipo.equalsIgnoreCase("Gato")) {
            System.out.println(nombre + " dice: Miau miau!");
        } else {
            System.out.println(nombre + " hace un sonido genérico.");
        }
    }

    public static void main(String[] args) {
        Main perro = new Main("Fido", "Perro");
        Main gato = new Main("Misi", "Gato");
       Main hamster = new Main("Pipo", "Hámster");

        perro.hacerSonido();
        gato.hacerSonido();
        hamster.hacerSonido();
    }
}

