
package main;


// Archivo: Reloj.java
public class Main {
    int horas;
    int minutos;

    public Main(int horas, int minutos) {
        // Simple validación para mantener los valores en un rango lógico
        this.horas = (horas >= 0 && horas < 24) ? horas : 0;
        this.minutos = (minutos >= 0 && minutos < 60) ? minutos : 0;
    }

    // Método para mostrar la hora formateada
    public void mostrarHora() {
        // String.format para asegurar dos dígitos (ej. 09:05)
        System.out.println(String.format("%02d:%02d", horas, minutos));
    }

    public static void main(String[] args) {
       Main miReloj = new Main(9, 5);
        miReloj.mostrarHora(); // Salida: 09:05

       Main otroReloj = new Main(14, 30);
        otroReloj.mostrarHora(); // Salida: 14:30
    }
}
