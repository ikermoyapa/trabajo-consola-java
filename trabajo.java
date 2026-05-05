import java.util.ArrayList;
import java.util.Scanner;

class Libro {
    String titulo;
    String autor;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void mostrarInfo() {
        System.out.println("Titulo: " + titulo + " | Autor: " + autor);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Libro> biblioteca = new ArrayList<>();

        biblioteca.add(new Libro("Cien años de soledad", "Gabriel Garcia Marquez"));
        biblioteca.add(new Libro("Don Quijote", "Miguel de Cervantes"));
        biblioteca.add(new Libro("El principito", "Antoine de Saint-Exupery"));

        int opcion;

        do {
            System.out.println("\n1. Agregar libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Titulo: ");
                    String t = sc.nextLine();
                    System.out.print("Autor: ");
                    String a = sc.nextLine();

                    biblioteca.add(new Libro(t, a));
                    break;

                case 2:
                    System.out.println("\n--- Lista de libros ---");
                    for (Libro l : biblioteca) {
                        l.mostrarInfo();
                    }
                    break;
            }

        } while (opcion != 3);
    }
}
