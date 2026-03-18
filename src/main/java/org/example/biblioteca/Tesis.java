package org.example.biblioteca;

/**
 * Subclase de MaterialBiblioteca que representa una tesis.
 */
public class Tesis extends MaterialBiblioteca {

    private String universidad;

    /** Constructor sin parámetros. */
    public Tesis() {
    }

    /** Constructor con parámetros. */
    public Tesis(String titulo, String autor, int anio, String universidad) {
        super(titulo, autor, anio);
        this.universidad = universidad;
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=== Tesis ===");
        super.mostrarInfo();
        System.out.println("Universidad: " + universidad);
    }
}
