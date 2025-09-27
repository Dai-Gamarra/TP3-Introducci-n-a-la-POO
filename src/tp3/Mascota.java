/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class Mascota {
    String nombre;
    String especie;
    int edad;

    void mostrarInfo() {
        System.out.println("[Mascota] " + nombre + " | Especie: " + especie + " | Edad: " + edad);
    }

    void cumplirAnios() { edad++; }
}
