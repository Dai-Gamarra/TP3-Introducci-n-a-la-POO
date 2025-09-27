/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class NaveEspacialMain {
    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial("Andrómeda", 50);
        nave.mostrarEstado();
        nave.avanzar(20);
        nave.avanzar(40);
        nave.recargarCombustible(60);
        nave.despegar();
        nave.avanzar(30);
        nave.mostrarEstado();
    }
}
