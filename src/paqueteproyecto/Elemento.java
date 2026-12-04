package paqueteproyecto;

import java.awt.Graphics;
import java.awt.Image;

/**
 * Clase base de TODO lo que aparece en el laberinto:
 * paredes, puntos, Pacman y fantasmas.
 *
 * ABSTRACCIÓN: es abstracta porque nunca se crea un "Elemento" suelto,
 * siempre se crea algo concreto (una Pared, un Punto, un Pacman...).
 *
 * ENCAPSULAMIENTO: todos los atributos son private y solo se
 * leen o cambian con getters y setters.
 */
public abstract class Elemento {
    // Posición en pixeles (esquina superior izquierda)
    private int x;
    private int y;

    // Tamaño en pixeles
    private int ancho;
    private int alto;

    // Imagen con la que se dibuja (puede ser null, como en Punto)
    private Image imagen;

    // Constructor: lo llaman las clases hijas con super(...)
    public Elemento(Image imagen, int x, int y, int ancho, int alto) {
        this.imagen = imagen;
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    /**
     * Método ABSTRACTO: no tiene cuerpo aquí.
     * Cada clase hija está OBLIGADA a escribir su propia versión.
     * POLIMORFISMO: Juego llama dibujar() sin saber qué tipo de elemento es,
     * y cada objeto se dibuja a su manera.
     */
    public abstract void dibujar(Graphics g);

    /**
     * Revisa si este elemento se encima con otro (colisión de rectángulos).
     * Hay colisión si los dos rectángulos se traslapan en X y también en Y.
     */
    public boolean colision(Elemento otro) {
        return x < otro.getX() + otro.getAncho() &&   // mi lado izquierdo está antes del lado derecho del otro
               x + ancho > otro.getX() &&             // mi lado derecho está después del lado izquierdo del otro
               y < otro.getY() + otro.getAlto() &&    // mi parte de arriba está antes de la parte de abajo del otro
               y + alto > otro.getY();                // mi parte de abajo está después de la parte de arriba del otro
    }

    // ===== Getters y setters (encapsulamiento) =====

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }

    public Image getImagen() { return imagen; }
    public void setImagen(Image imagen) { this.imagen = imagen; }
}