package org.example.biblioteca;

/**
 * Clase base que representa un material de biblioteca.
 * Aplica encapsulamiento mediante modificadores de acceso privados.
 */
public class MaterialBiblioteca {

    private String titulo;
    private String autor;
    private int anio;

    /** Constructor sin parámetros. */
    public MaterialBiblioteca() {
    }

    /** Constructor con parámetros. */
    public MaterialBiblioteca(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    // --- Getters ---

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    // --- Setters ---

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    /** Muestra la información básica del material. */
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor:  " + autor);
        System.out.println("Año:    " + anio);
    }
}
