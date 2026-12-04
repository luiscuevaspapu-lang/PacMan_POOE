package paqueteproyecto;

import java.awt.Image;
import java.util.ArrayList;

//El personaje que controla el jugador.
 
 // Ya tiene posición, dirección, velocidad y la lógica de paredes;
 
public class Pacman extends Personaje {
    private int vidas = 3;
    private int puntaje = 0;

    // La última flecha que presionó el jugador.
    // ' ' (espacio) significa "no hay ninguna pendiente".
    // Se guarda porque a veces no se puede girar justo en ese momento (hay pared),
    // y así Pacman gira en cuanto llega a un cruce.
    private char direccionDeseada = ' ';

    // Una imagen por dirección, para que Pacman "mire" hacia donde va
    private Image imagenArriba;
    private Image imagenAbajo;
    private Image imagenIzquierda;
    private Image imagenDerecha;

    public Pacman(Image arriba, Image abajo, Image izquierda, Image derecha,
                  int x, int y, int tam, int paso) {
        super(derecha, x, y, tam, paso);   // empieza mirando a la derecha
        this.imagenArriba = arriba;
        this.imagenAbajo = abajo;
        this.imagenIzquierda = izquierda;
        this.imagenDerecha = derecha;
    }

    /**
     * SOBRESCRITURA de mover(): así se mueve Pacman en cada cuadro.
     */
    @Override
    public void mover(Juego juego) {
        // Si el jugador pidió girar, lo intentamos.
        // Si se pudo, ya no hay dirección pendiente.
        // Si no se pudo (hay pared), se vuelve a intentar en el siguiente cuadro.
        if (direccionDeseada != ' ' && cambiarDireccion(direccionDeseada, juego.getParedes())) {
            direccionDeseada = ' ';
        }

        // Avanza en la dirección actual (si hay pared enfrente, se queda quieto)
        avanzar(juego);
    }

    /**
     * SOBRESCRITURA con super: hace lo mismo que en Personaje,
     * y además cambia la imagen para que mire hacia donde va.
     */
    @Override
    public boolean cambiarDireccion(char d, ArrayList<Pared> paredes) {
        // Primero hace lo normal (la versión de Personaje)
        boolean cambio = super.cambiarDireccion(d, paredes);

        // Si sí cambió, actualizamos la imagen
        if (cambio) {
            if (d == 'U') setImagen(imagenArriba);
            else if (d == 'D') setImagen(imagenAbajo);
            else if (d == 'L') setImagen(imagenIzquierda);
            else if (d == 'R') setImagen(imagenDerecha);
        }
        return cambio;
    }

    /**
     * SOBRESCRITURA con super: regresa a su posición inicial (versión de Personaje)
     * y además borra la dirección pendiente y vuelve a mirar a la derecha.
     */
    @Override
    public void reiniciar() {
        super.reiniciar();
        direccionDeseada = ' ';
        setImagen(imagenDerecha);
    }

    // Suma puntos al puntaje (se llama al comer un punto)
    public void sumar(int valor) { puntaje += valor; }

    // Quita una vida (se llama cuando lo toca un fantasma)
    public void perderVida() { vidas--; }

    public int getVidas() { return vidas; }
    public int getPuntaje() { return puntaje; }

    // Lo usa el teclado (Juego.keyReleased) para guardar la flecha presionada
    public void setDireccionDeseada(char d) { direccionDeseada = d; }
}