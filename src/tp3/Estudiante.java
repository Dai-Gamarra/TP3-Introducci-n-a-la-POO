/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion; // 0..10

    void mostrarInfo() {
        System.out.println("[Estudiante] " + nombre + " " + apellido +
                " | Curso: " + curso + " | Calificación: " + calificacion);
    }

    void subirCalificacion(double puntos) {
        calificacion += puntos;
        if (calificacion > 10) calificacion = 10;
    }

    void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        if (calificacion < 0) calificacion = 0;
    }
    
}
