package paqueteproyecto;

import java.awt.Image;

/**
 * Fantasma ROSA: no va a donde está Pacman, sino a donde VA a estar.
 * Apunta 4 casillas adelante de Pacman, en la dirección hacia donde se mueve,
 * para cerrarle el paso.
 *
 * HERENCIA: Fantasma3 extends Fantasma. Ya sabe moverse, usar túneles
 * y confundirse; solo decide A DÓNDE quiere ir.
 */
public class Fantasma3 extends Fantasma {

    public Fantasma3(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    /**
     * SOBRESCRITURA (POLIMORFISMO): calcula un punto 4 casillas adelante de Pacman
     * y usa direccionHacia() (heredado de Fantasma) para ir hacia ese punto.
     */
    @Override
    public char elegirDireccion(Juego juego) {
        Pacman pacman = juego.getPacman();
        int adelante = juego.getTamCasilla() * 4;   // 4 casillas en pixeles

        // Empezamos con la posición de Pacman...
        int objetivoX = pacman.getX();
        int objetivoY = pacman.getY();

        // ...y la movemos 4 casillas hacia donde está mirando
        char d = pacman.getDireccion();
        if (d == 'U') objetivoY -= adelante;
        else if (d == 'D') objetivoY += adelante;
        else if (d == 'L') objetivoX -= adelante;
        else if (d == 'R') objetivoX += adelante;

        return direccionHacia(objetivoX, objetivoY, juego.getParedes());
    }
}