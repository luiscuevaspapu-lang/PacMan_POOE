package paqueteproyecto;

import java.awt.Image;

/**
 * Fantasma VERDE, el "patrullero": recorre las 4 esquinas del mapa en orden,
 * una tras otra, sin fijarse en Pacman.
 * Es predecible, pero te va cerrando zonas del laberinto.
 *
 * HERENCIA: Fantasma5 extends Fantasma. Solo decide A DÓNDE quiere ir.
 * ENCAPSULAMIENTO: tiene su propio atributo privado para recordar
 * a qué esquina va.
 */
public class Fantasma5 extends Fantasma {

    // A qué esquina va ahorita:
    // 0 = arriba-izquierda, 1 = arriba-derecha, 2 = abajo-derecha, 3 = abajo-izquierda
    private int esquinaActual = 0;

    // Cuántas decisiones lleva intentando llegar a la esquina actual.
    // Si se tarda demasiado (se atoró dando vueltas), se rinde y pasa a la siguiente.
    private int intentos = 0;
    private static final int MAX_INTENTOS = 40;

    public Fantasma5(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    /**
     * SOBRESCRITURA (POLIMORFISMO): va hacia la esquina que le toca.
     * Cuando llega cerca (a 2 casillas o menos), cambia a la siguiente.
     * Si se tarda mucho en llegar (porque se atoró), también cambia a la siguiente.
     */
    @Override
    public char elegirDireccion(Juego juego) {
        int tam = juego.getTamCasilla();

        // Tamaño del tablero. getPreferredSize() viene de JPanel (Juego lo hereda).
        int ancho = juego.getPreferredSize().width;
        int alto = juego.getPreferredSize().height;

        // Las 4 esquinas, una casilla hacia adentro del borde
        int[] esquinasX = {tam, ancho - 2 * tam, ancho - 2 * tam, tam};
        int[] esquinasY = {tam, tam, alto - 2 * tam, alto - 2 * tam};

        int objetivoX = esquinasX[esquinaActual];
        int objetivoY = esquinasY[esquinaActual];

        // ¿Ya llegó cerca de la esquina (a 2 casillas o menos)
        // o ya se tardó demasiado intentando?
        int dx = getX() - objetivoX;
        int dy = getY() - objetivoY;
        int cerca = 2 * tam;
        intentos++;
        if (dx * dx + dy * dy <= cerca * cerca || intentos > MAX_INTENTOS) {
            // Pasa a la siguiente esquina; después de la 3 vuelve a la 0
            esquinaActual = (esquinaActual + 1) % 4;
            intentos = 0;
            objetivoX = esquinasX[esquinaActual];
            objetivoY = esquinasY[esquinaActual];
        }

        return direccionHacia(objetivoX, objetivoY, juego.getParedes());
    }

    /**
     * SOBRESCRITURA con super: además de regresar a su lugar,
     * vuelve a empezar su ronda desde la primera esquina.
     */
    @Override
    public void reiniciar() {
        super.reiniciar();
        esquinaActual = 0;
        intentos = 0;
    }
}