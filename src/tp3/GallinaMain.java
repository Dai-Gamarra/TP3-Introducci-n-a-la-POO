/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class GallinaMain {
     public static void main(String[] args) {
        Gallina g1 = new Gallina(); g1.idGallina = 1; g1.edad = 10;
        Gallina g2 = new Gallina(); g2.idGallina = 2; g2.edad = 8;

        g1.envejecer(); g1.ponerHuevo(); g1.ponerHuevo();
        g2.ponerHuevo();

        g1.mostrarEstado();
        g2.mostrarEstado();
    }
}
