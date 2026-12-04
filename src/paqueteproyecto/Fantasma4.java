package paqueteproyecto;

import java.awt.Image;

/**
 * Fantasma NARANJA: el más impredecible.
 * - Si está LEJOS de Pacman (más de 8 casillas), lo persigue.
 * - Si está CERCA, se "asusta" y se va a la esquina de abajo a la izquierda.
 * Por eso a veces se acerca y luego se aleja.
 *
 * HERENCIA: Fantasma4 extends Fantasma. Solo decide A DÓNDE quiere ir.
 */
public class Fantasma4 extends Fantasma {

    public Fantasma4(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    /**
     * SOBRESCRITURA (POLIMORFISMO): escoge su objetivo según qué tan cerca está de Pacman.
     */
    @Override
    public char elegirDireccion(Juego juego) {
        Pacman pacman = juego.getPacman();

        // Distancia a Pacman (al cuadrado, para no sacar raíz; ver direccionHacia)
        int dx = getX() - pacman.getX();
        int dy = getY() - pacman.getY();
        int distancia = dx * dx + dy * dy;

        // 8 casillas, también al cuadrado para poder comparar
        int limite = juego.getTamCasilla() * 8;
        int limiteCuadrado = limite * limite;

        if (distancia > limiteCuadrado) {
            // Lejos: lo persigue, igual que Fantasma1
            return direccionHacia(pacman.getX(), pacman.getY(), juego.getParedes());
        } else {
            // Cerca: se va a la esquina de abajo a la izquierda.
            // getHeight() viene de JPanel (Juego lo hereda) y es el alto de la ventana.
            return direccionHacia(0, juego.getHeight(), juego.getParedes());
        }
    }
}