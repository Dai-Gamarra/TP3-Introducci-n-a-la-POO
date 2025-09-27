/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class NaveEspacial {
    String nombre;
    int combustible;
    final int CAPACIDAD_MAX = 100;

    public NaveEspacial(String nombre, int combustibleInicial) {
        this.nombre = nombre;
        this.combustible = Math.max(0, Math.min(combustibleInicial, CAPACIDAD_MAX));
    }

    public boolean despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " despegó. Combustible: " + combustible);
            return true;
        }
        System.out.println("No hay combustible suficiente para despegar.");
        return false;
    }

    public boolean avanzar(int distancia) {
        if (distancia <= 0) return true;
        if (combustible >= distancia) {
            combustible -= distancia;
            System.out.println(nombre + " avanzó " + distancia + " u. Combustible: " + combustible);
            return true;
        }
        System.out.println("Combustible insuficiente para avanzar " + distancia + " u.");
        return false;
    }

    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) return;
        int nuevo = Math.min(CAPACIDAD_MAX, combustible + cantidad);
        int cargado = nuevo - combustible;
        combustible = nuevo;
        System.out.println("Recargados " + cargado + " u. (Tanque: " + combustible + "/" + CAPACIDAD_MAX + ")");
    }

    public void mostrarEstado() {
        System.out.println("[Nave] " + nombre + " | Combustible: " + combustible + "/" + CAPACIDAD_MAX);
    }
}
