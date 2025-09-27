/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author dai
 */
public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion);
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    public void setAnioPublicacion(int anio) {
        int actual = java.time.Year.now().getValue();
        if (anio >= 1450 && anio <= actual) {
            this.anioPublicacion = anio;
        } else {
            System.out.println("Año inválido: " + anio + ". Se mantiene " + this.anioPublicacion);
        }
    }

    public void mostrar() {
        System.out.println("[Libro] \"" + titulo + "\" - " + autor + " (" + anioPublicacion + ")");
    }
    
}
