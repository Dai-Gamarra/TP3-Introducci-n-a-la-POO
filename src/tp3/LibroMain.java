/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class LibroMain {
    public static void main(String[] args) {
        Libro l = new Libro("El Martín Fierro", "José Hernández", 1872);
        l.mostrar();
        l.setAnioPublicacion(3000); // inválido
        l.setAnioPublicacion(1879); // válido
        l.mostrar();
        System.out.println("Título: " + l.getTitulo() + " | Autor: " + l.getAutor());
    }
}
