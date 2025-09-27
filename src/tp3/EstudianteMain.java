/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class EstudianteMain {
     public static void main(String[] args) {
        Estudiante e = new Estudiante();
        e.nombre = "Ana";
        e.apellido = "Pérez";
        e.curso = "POO";
        e.calificacion = 6.5;

        e.mostrarInfo();
        e.subirCalificacion(1.0);
        e.bajarCalificacion(3.0);
        e.mostrarInfo();
    }
}
