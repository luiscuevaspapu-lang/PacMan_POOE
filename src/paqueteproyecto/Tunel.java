package paqueteproyecto;

import java.awt.Graphics;

/**
 * Un túnel en el borde del laberinto.
 * Si un personaje entra por un túnel, sale por el túnel del otro lado.
 *
 * HERENCIA: Tunel extends Elemento, porque es algo que está en el mapa
 * (tiene posición y tamaño), pero con un comportamiento propio: teletransportar.
 */
public class Tunel extends Elemento {

    // El túnel del otro lado (su pareja). Mapa se encarga de asignarlo.
    private Tunel destino;

    public Tunel(int x, int y, int tam) {
        super(null, x, y, tam, tam);   // el túnel no tiene imagen
    }

    /**
     * Manda al personaje junto al túnel de destino.
     *
     * POLIMORFISMO: recibe un Personaje, así que funciona igual
     * con Pacman, Fantasma1, Fantasma2 o cualquier fantasma nuevo.
     *
     * No lo pone ENCIMA del destino, sino una casilla hacia adentro del laberinto.
     * Si lo pusiera encima, en el siguiente cuadro volvería a tocar el túnel
     * y se regresaría, y se quedaría rebotando para siempre.
     * Como su velocidad no cambia, sigue caminando en la misma dirección.
     */
    public void teletransportar(Personaje p) {
        int tam = destino.getAncho();

        if (destino.getX() < getX()) {
            // El destino está a la izquierda: sale a la derecha de él (hacia adentro)
            p.setX(destino.getX() + tam);
        } else {
            // El destino está a la derecha: sale a la izquierda de él (hacia adentro)
            p.setX(destino.getX() - tam);
        }
        p.setY(destino.getY());
    }

    /**
     * SOBRESCRITURA: el túnel no se dibuja (se ve como pasillo negro),
     * pero hay que escribir el método porque en Elemento es abstracto.
     */
    @Override
    public void dibujar(Graphics g) {
        // No dibuja nada a propósito
    }

    public void setDestino(Tunel destino) { this.destino = destino; }
}