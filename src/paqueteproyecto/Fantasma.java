package paqueteproyecto;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Random;

/**
 * Clase base de todos los fantasmas.
 *
 * ABSTRACCIÓN: es abstracta porque no existe un "fantasma genérico";
 * siempre se crea uno concreto (Fantasma1, Fantasma2...).
 *
 * Aquí va lo que comparten todos los fantasmas: CÓMO se mueven.
 * Lo único que cambia entre fantasmas es A DÓNDE deciden ir,
 * y eso lo decide cada uno en elegirDireccion().
 */
public abstract class Fantasma extends Personaje {
    // Para escoger direcciones al azar
    private Random random = new Random();

    // Las 4 direcciones posibles
    private char[] direcciones = {'U', 'D', 'L', 'R'};

    // Cuántos cuadros le quedan "confundido" (sin saber dónde está Pacman).
    // Mientras sea mayor que 0, se mueve al azar en vez de usar su elegirDireccion().
    // 0 = no está confundido.
    private int tiempoConfundido = 0;

    public Fantasma(Image imagen, int x, int y, int tam, int paso) {
        super(imagen, x, y, tam, paso);
    }

    /**
     * Método ABSTRACTO: cada tipo de fantasma decide a dónde ir.
     * Aquí está el POLIMORFISMO: mover() llama a elegirDireccion(),
     * y Java ejecuta la versión del fantasma que realmente es (Fantasma1, Fantasma2...).
     *
     * Para agregar un fantasma nuevo solo hay que crear una clase que
     * herede de Fantasma y escriba este método. Juego no cambia.
     */
    public abstract char elegirDireccion(Juego juego);

    /**
     * SOBRESCRITURA de mover(): así se mueven TODOS los fantasmas.
     */
    @Override
    public void mover(Juego juego) {
        int tam = juego.getTamCasilla();

        // Solo decide a dónde ir cuando está justo en el centro de una casilla,
        // que es donde puede haber cruces. Entre casilla y casilla sigue recto.
        // (Si x y y son múltiplos del tamaño de casilla, está alineado.)
        if (getX() % tam == 0 && getY() % tam == 0) {
            char nueva;
            if (tiempoConfundido > 0) {
                // Está confundido: perdió el rastro de Pacman, así que se mueve al azar
                nueva = direccionAlAzar(juego.getParedes());
            } else {
                // Normal: cada fantasma decide a su manera (llamada polimórfica)
                nueva = elegirDireccion(juego);
            }
            cambiarDireccion(nueva, juego.getParedes());
        }

        // Avanza. Si aun así chocó con una pared, escoge otra dirección al azar.
        if (!avanzar(juego)) {
            cambiarDireccion(direccionAlAzar(juego.getParedes()), juego.getParedes());
        }

        // Cada cuadro que pasa, se le quita un poco la confusión
        if (tiempoConfundido > 0) {
            tiempoConfundido--;
        }
    }

    /**
     * Hace que el fantasma pierda el rastro de Pacman durante cierta cantidad de cuadros.
     * Se llama cuando Pacman cruza un túnel.
     * (A 20 cuadros por segundo: 60 cuadros = 3 segundos.)
     */
    public void confundir(int cuadros) {
        tiempoConfundido = cuadros;
    }

    /**
     * SOBRESCRITURA con super: regresa a su posición inicial (versión de Personaje)
     * y además se le quita la confusión, para que la nueva vida empiece normal.
     */
    @Override
    public void reiniciar() {
        super.reiniciar();
        tiempoConfundido = 0;
    }

    public int getTiempoConfundido() { return tiempoConfundido; }

    /**
     * Devuelve la dirección que más lo ACERCA al punto (objX, objY).
     * Prueba las 4 direcciones y se queda con la que deja menor distancia.
     */
    public char direccionHacia(int objX, int objY, ArrayList<Pared> paredes) {
        char mejor = ' ';                          // todavía no hay ninguna
        int menorDistancia = Integer.MAX_VALUE;    // empezamos con la distancia más grande posible

        for (char d : direcciones) {
            // No se da la vuelta en U (se vería raro) y no va hacia paredes
            if (d == opuesta(getDireccion()) || !puedeIr(d, paredes)) {
                continue;   // salta a la siguiente dirección
            }

            // Distancia desde donde quedaría hasta el objetivo.
            // Usamos la distancia al cuadrado (dx² + dy²); para comparar
            // cuál es más chica no hace falta sacar la raíz.
            int dx = siguienteX(d) - objX;
            int dy = siguienteY(d) - objY;
            int distancia = dx * dx + dy * dy;

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                mejor = d;
            }
        }

        // Si no encontró ninguna (callejón sin salida), se da la vuelta
        if (mejor == ' ') {
            return opuesta(getDireccion());
        }
        return mejor;
    }

    /**
     * Devuelve una dirección válida (sin pared) escogida al azar.
     */
    public char direccionAlAzar(ArrayList<Pared> paredes) {
        // Guardamos aquí las direcciones posibles
        char[] validas = new char[4];
        int cantidad = 0;

        for (char d : direcciones) {
            // Sin vuelta en U y sin pared
            if (d != opuesta(getDireccion()) && puedeIr(d, paredes)) {
                validas[cantidad] = d;
                cantidad++;
            }
        }

        // Si no hay ninguna (callejón sin salida), se da la vuelta
        if (cantidad == 0) {
            return opuesta(getDireccion());
        }

        // Escoge una de las válidas al azar
        return validas[random.nextInt(cantidad)];
    }

    /**
     * Devuelve la dirección contraria (arriba <-> abajo, izquierda <-> derecha).
     * Es private porque solo la usa esta clase.
     */
    private char opuesta(char d) {
        if (d == 'U') return 'D';
        if (d == 'D') return 'U';
        if (d == 'L') return 'R';
        return 'L';
    }
}