package paqueteproyecto;

import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;


 // Todo lo que se MUEVE en el juego: Pacman y los fantasmas.

 // comparten: dirección, velocidad, posición inicial y la lógica para no atravesar paredes.
 
public abstract class Personaje extends Elemento {
    // Hacia dónde va: U = arriba, D = abajo, L = izquierda, R = derecha
    private char direccion = 'U';

    // Cuántos pixeles se mueve en cada cuadro en X y en Y
    private int velocidadX = 0;
    private int velocidadY = 0;

    // Cuántos pixeles avanza por cuadro
    private int paso;

    // Posición donde empezó, para regresarlo ahí cuando se reinicia
    private int xInicial;
    private int yInicial;

    public Personaje(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, tam);
        this.paso = paso;
        this.xInicial = x;   // guardamos la posición de inicio
        this.yInicial = y;
    }

    
    //Método ABSTRACTO: cada personaje decide cómo se mueve.
    // Pacman se mueve según el teclado; cada fantasma según su propia lógica.
    // POLIMORFISMO: Juego llama mover() y cada uno hace lo suyo.
     
    public abstract void mover(Juego juego);

    /**
     * Cambia la dirección SOLO si no hay pared hacia allá.
     * Devuelve true si sí pudo cambiar, false si no.
     */
    public boolean cambiarDireccion(char d, ArrayList<Pared> paredes) {
        if (puedeIr(d, paredes)) {
            direccion = d;
            // La velocidad es la diferencia entre a dónde llegaría y dónde está ahora
            velocidadX = siguienteX(d) - getX();
            velocidadY = siguienteY(d) - getY();
            return true;
        }
        return false;
    }

    //Revisa si puede dar un paso en la dirección d sin chocar con una pared.
    //se mueve "de prueba", revisa si choca y luego regresa a donde estaba.     
    public boolean puedeIr(char d, ArrayList<Pared> paredes) {
        // Guardamos dónde está ahorita
        int xActual = getX();
        int yActual = getY();

        // Se mueve de prueba un paso en esa dirección
        setX(siguienteX(d));
        setY(siguienteY(d));

        // ¿Chocó con alguna pared?
        boolean choca = chocaConPared(paredes);

        // Lo regresamos a donde estaba (solo era una prueba)
        setX(xActual);
        setY(yActual);

        return !choca;
    }

    /**
     * Avanza un paso según su velocidad.
     * Si después de avanzar quedó encima de una pared, se regresa.
     * Devuelve false si una pared lo detuvo.
     */
    public boolean avanzar(Juego juego) {
        setX(getX() + velocidadX);
        setY(getY() + velocidadY);

        if (chocaConPared(juego.getParedes())) {
            // Se regresa el paso que dio
            setX(getX() - velocidadX);
            setY(getY() - velocidadY);
            return false;
        }
        return true;
    }

    /**
     * Regresa al personaje a su posición inicial y lo deja quieto.
     * Se usa cuando Pacman pierde una vida.
     */
    public void reiniciar() {
        setX(xInicial);
        setY(yInicial);
        velocidadX = 0;
        velocidadY = 0;
    }

    /**
     * SOBRESCRITURA: los personajes se dibujan con su imagen.
     * (Pacman y los fantasmas usan esta versión tal cual.)
     */
    @Override
    public void dibujar(Graphics g) {
        g.drawImage(getImagen(), getX(), getY(), getAncho(), getAlto(), null);
    }

    /**
     * Calcula en qué X quedaría si diera un paso en la dirección d.
     * Solo izquierda y derecha cambian la X.
     */
    public int siguienteX(char d) {
        if (d == 'L') return getX() - paso;
        if (d == 'R') return getX() + paso;
        return getX();
    }

    /**
     * Calcula en qué Y quedaría si diera un paso en la dirección d.
     * Solo arriba y abajo cambian la Y (en pantalla, Y crece hacia abajo).
     */
    public int siguienteY(char d) {
        if (d == 'U') return getY() - paso;
        if (d == 'D') return getY() + paso;
        return getY();
    }

    /**
     * Revisa si está encima de alguna pared.
     * Es private porque solo lo usa esta clase (encapsulamiento).
     */
    private boolean chocaConPared(ArrayList<Pared> paredes) {
        for (Pared pared : paredes) {
            if (colision(pared)) {   // colision() viene heredado de Elemento
                return true;
            }
        }
        return false;
    }

    public char getDireccion() { return direccion; }
}