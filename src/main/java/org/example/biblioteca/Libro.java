package org.example.biblioteca;

/**
 * Subclase de MaterialBiblioteca que representa un libro.
 */
public class Libro extends MaterialBiblioteca {

    private String genero;

    /** Constructor sin parámetros. */
    public Libro() {
    }

    /** Constructor con parámetros. */
    public Libro(String titulo, String autor, int anio, String genero) {
        super(titulo, autor, anio);
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Libro ===");
        super.mostrarInfo();
        System.out.println("Género: " + genero);
    }
}
