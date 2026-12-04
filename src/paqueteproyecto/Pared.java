package paqueteproyecto;

import java.awt.Graphics;
import java.awt.Image;

/**
 * Una pared del laberinto. No se mueve, solo bloquea el paso.
 *
 * HERENCIA: Pared extends Elemento, así que ya tiene x, y, ancho, alto e imagen
 * sin tener que volver a escribirlos.
 */
public class Pared extends Elemento {

    // Las paredes son cuadradas, por eso solo reciben un tamaño (tam)
    public Pared(Image imagen, int x, int y, int tam) {
        super(imagen, x, y, tam, tam);   // llama al constructor de Elemento
    }

    /**
     * SOBRESCRITURA (@Override): aquí escribimos la versión de dibujar() para Pared.
     * La pared se dibuja con su imagen.
     */
    @Override
    public void dibujar(Graphics g) {
        g.drawImage(getImagen(), getX(), getY(), getAncho(), getAlto(), null);
    }
}