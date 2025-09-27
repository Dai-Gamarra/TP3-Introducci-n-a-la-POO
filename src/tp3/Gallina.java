/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;

    void ponerHuevo() { huevosPuestos++; }
    void envejecer() { edad++; }

    void mostrarEstado() {
        System.out.println("[Gallina #" + idGallina + "] Edad: " + edad + " | Huevos: " + huevosPuestos);
    }
}
