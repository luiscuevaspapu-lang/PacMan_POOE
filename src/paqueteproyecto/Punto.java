package paqueteproyecto;

import java.awt.Color;
import java.awt.Graphics;

// Un punto (la comida) que Pacman se come para sumar puntaje.

public class Punto extends Elemento {
    // Cuántos puntos da al comérselo
    private int valor;

    public Punto(int x, int y, int tam, int valor) {
        super(null, x, y, tam, tam);  // el punto no usa imagen, por eso pasamos null
        this.valor = valor;
    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillRect(getX(), getY(), getAncho(), getAlto());
    }

    public int getValor() { return valor; }
}