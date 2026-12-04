package paqueteproyecto;

import java.awt.Image;

//se pasea por el laberinto al azar.

public class Fantasma2 extends Fantasma {

    public Fantasma2(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    @Override
    public char elegirDireccion(Juego juego) {
        return direccionAlAzar(juego.getParedes());
    }
}