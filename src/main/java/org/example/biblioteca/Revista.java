package org.example.biblioteca;

/**
 * Subclase de MaterialBiblioteca que representa una revista.
 */
public class Revista extends MaterialBiblioteca {

    private int numeroEdicion;

    /** Constructor sin parámetros. */
    public Revista() {
    }

    /** Constructor con parámetros. */
    public Revista(String titulo, String autor, int anio, int numeroEdicion) {
        super(titulo, autor, anio);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Revista ===");
        super.mostrarInfo();
        System.out.println("Número de edición: " + numeroEdicion);
    }
}
