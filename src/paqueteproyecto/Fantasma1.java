package paqueteproyecto;

import java.awt.Image;

//persigue directamente a Pacman.
 
public class Fantasma1 extends Fantasma {

    public Fantasma1(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    
    @Override
    public char elegirDireccion(Juego juego) {
        Pacman pacman = juego.getPacman();
        // El objetivo es la posición actual de Pacman
        return direccionHacia(pacman.getX(), pacman.getY(), juego.getParedes());
    }
}