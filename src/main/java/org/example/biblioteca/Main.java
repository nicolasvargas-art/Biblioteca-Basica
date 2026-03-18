package org.example.biblioteca;

/**
 * Clase principal que demuestra el uso de herencia y polimorfismo
 * con un arreglo de MaterialBiblioteca.
 */
public class Main {

    public static void main(String[] args) {
        // Arreglo polimórfico de tamaño 3
        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        materiales[0] = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo mágico");
        materiales[1] = new Revista("National Geographic", "Varios autores", 2023, 450);
        materiales[2] = new Tesis("Impacto del cambio climático en ecosistemas andinos",
                "Ana López", 2022, "Universidad Nacional de Colombia");

        // Recorrer el arreglo e invocar mostrarInfo() en cada posición (polimorfismo)
        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
            System.out.println();
        }
    }
}
