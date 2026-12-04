package paqueteproyecto;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Controla toda la partida: el ciclo del juego, las colisiones,
 * el dibujo en pantalla y el teclado.
 *
 * HERENCIA de una clase de Java: extends JPanel, para ser un panel que se dibuja en la ventana.
 * INTERFACES de Java:
 *   - ActionListener: el Timer le avisa cada 50 ms (actionPerformed).
 *   - KeyListener: Java le avisa cuando se usa el teclado (keyReleased).
 */
public class Juego extends JPanel implements ActionListener, KeyListener {
    // Solo para quitar la advertencia de JPanel; no afecta el juego
    private static final long serialVersionUID = 1L;

    private Mapa mapa;                        // crea los objetos del laberinto
    private ArrayList<Pared> paredes;
    private ArrayList<Punto> comida;
    private ArrayList<Fantasma> fantasmas;    // Juego no sabe si son Fantasma1 o Fantasma2, solo que son Fantasma
    private ArrayList<Tunel> tuneles;         // los túneles de los bordes
    private Pacman pacman;
    private Timer ciclo;                      // repite el ciclo del juego cada 50 ms
    private boolean gameOver;                 // ¿ya terminó la partida?
    private boolean gano;                     // si terminó, ¿ganó (true) o perdió (false)?

    public Juego() {
        // Casillas de 24x24 pixeles
        mapa = new Mapa(24);

        // Configuración del panel
        setPreferredSize(new Dimension(mapa.getAnchoTablero(), mapa.getAltoTablero()));
        setBackground(Color.BLACK);
        addKeyListener(this);   // este mismo objeto escucha el teclado
        setFocusable(true);     // necesario para poder recibir teclas

        // El Timer llama a actionPerformed() cada 50 ms (20 cuadros por segundo)
        ciclo = new Timer(50, this);
        iniciarPartida();
    }

    /**
     * Prepara una partida nueva: carga el mapa desde cero y arranca el ciclo.
     */
    private void iniciarPartida() {
        mapa.cargar();
        paredes = mapa.getParedes();
        comida = mapa.getComida();
        fantasmas = mapa.getFantasmas();
        tuneles = mapa.getTuneles();
        pacman = mapa.getPacman();
        gameOver = false;
        gano = false;
        ciclo.start();
    }

    /**
     * EL CICLO DEL JUEGO. El Timer lo llama automáticamente cada 50 ms,
     * aunque el jugador no presione nada.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Mover a Pacman
        pacman.mover(this);

        // 2. Mover a cada fantasma.
        //    POLIMORFISMO: f puede ser Fantasma1 o Fantasma2; cada uno se mueve a su manera.
        for (Fantasma f : fantasmas) {
            f.mover(this);
        }

        // 3. Si alguien entró a un túnel, mandarlo al otro lado
        revisarTuneles();

        // 4. Revisar si alguien chocó con algo
        revisarColisiones();

        // 5. Volver a dibujar la pantalla (Java llama a paintComponent)
        repaint();

        // Si la partida terminó, detenemos el ciclo
        if (gameOver) {
            ciclo.stop();
        }
    }

    /**
     * Si Pacman o algún fantasma toca un túnel, lo manda al túnel del otro lado.
     * POLIMORFISMO: teletransportar() recibe un Personaje,
     * así que le podemos pasar tanto a Pacman como a cualquier fantasma.
     */
    private void revisarTuneles() {
        for (Tunel t : tuneles) {
            if (pacman.colision(t)) {
                t.teletransportar(pacman);

                // Pacman cruzó: todos los fantasmas pierden su rastro por 3 segundos
                // (60 cuadros × 50 ms = 3000 ms)
                for (Fantasma f : fantasmas) {
                    f.confundir(60);
                }
            }
            for (Fantasma f : fantasmas) {
                if (f.colision(t)) {
                    t.teletransportar(f);
                }
            }
        }
    }

    /**
     * Revisa los choques de Pacman con la comida y con los fantasmas.
     */
    private void revisarColisiones() {
        // ¿Pacman toca un punto?
        // Lo buscamos primero y lo quitamos después, porque no se puede
        // borrar de una lista mientras se recorre con for-each.
        Punto comido = null;
        for (Punto p : comida) {
            if (pacman.colision(p)) {
                comido = p;
                break;
            }
        }
        if (comido != null) {
            pacman.sumar(comido.getValor());
            comida.remove(comido);
        }

        // ¿Ya no quedan puntos? Entonces ganó
        if (comida.isEmpty()) {
            gameOver = true;
            gano = true;
            return;
        }

        // ¿Pacman toca un fantasma?
        for (Fantasma f : fantasmas) {
            if (pacman.colision(f)) {
                pacman.perderVida();
                if (pacman.getVidas() == 0) {
                    gameOver = true;          // se quedó sin vidas: perdió
                } else {
                    reiniciarPosiciones();    // todavía tiene vidas: todos regresan a su lugar
                }
                return;
            }
        }
    }

    /**
     * Regresa a Pacman y a todos los fantasmas a su posición inicial.
     */
    private void reiniciarPosiciones() {
        pacman.reiniciar();
        for (Fantasma f : fantasmas) {
            f.reiniciar();
        }
    }

    /**
     * Dibuja todo en pantalla. Java lo llama cada vez que hacemos repaint().
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);   // limpia la pantalla con el fondo negro

        // POLIMORFISMO: juntamos paredes, puntos, túneles, fantasmas y Pacman en una sola
        // lista de Elemento y llamamos dibujar() a cada uno.
        // Cada objeto se dibuja con SU propia versión del método.
        ArrayList<Elemento> elementos = new ArrayList<>();
        elementos.addAll(paredes);
        elementos.addAll(comida);
        elementos.addAll(tuneles);
        elementos.addAll(fantasmas);
        elementos.add(pacman);
        for (Elemento e : elementos) {
            e.dibujar(g);
        }

        // Texto de arriba: vidas y puntaje, o el mensaje final
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        int tam = mapa.getTamCasilla();
        if (gameOver && gano) {
            g.drawString("¡Ganaste! Puntaje: " + pacman.getPuntaje() + "  (presiona una tecla)", tam / 2, 18);
        } else if (gameOver) {
            g.drawString("Game Over. Puntaje: " + pacman.getPuntaje() + "  (presiona una tecla)", tam / 2, 18);
        } else {
            g.drawString("Vidas: " + pacman.getVidas() + "  Puntaje: " + pacman.getPuntaje(), tam / 2, 18);
        }
    }

    /**
     * Java lo llama cuando el jugador suelta una tecla.
     * Funciona aparte del ciclo: solo GUARDA la dirección,
     * y Pacman la usa en la siguiente vuelta del ciclo.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        // Si la partida ya terminó, cualquier tecla empieza una nueva
        if (gameOver) {
            iniciarPartida();
            return;
        }

        // Si es una flecha, guardamos la dirección que quiere el jugador
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            pacman.setDireccionDeseada('U');
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            pacman.setDireccionDeseada('D');
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            pacman.setDireccionDeseada('L');
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            pacman.setDireccionDeseada('R');
        }
        // Cualquier otra tecla no hace nada
    }

    // La interfaz KeyListener OBLIGA a escribir estos dos métodos,
    // pero no los necesitamos, así que se quedan vacíos.
    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {}

    // ===== Getters: los usan Pacman y los fantasmas para moverse =====

    public Pacman getPacman() { return pacman; }
    public ArrayList<Pared> getParedes() { return paredes; }
    public int getTamCasilla() { return mapa.getTamCasilla(); }
}