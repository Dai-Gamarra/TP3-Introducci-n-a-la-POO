/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class MascotaMain {
    public static void main(String[] args) {
        Mascota m = new Mascota();
        m.nombre = "Luna";
        m.especie = "Perro";
        m.edad = 2;

        m.mostrarInfo();
        m.cumplirAnios();
        m.mostrarInfo();
    }
}
