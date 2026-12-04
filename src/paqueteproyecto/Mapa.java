package paqueteproyecto;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.ImageIcon;

/**
 * Se encarga de leer el laberinto y crear todos los objetos del juego.
 *
 * Separarlo de Juego hace que cada clase tenga una sola responsabilidad:
 * Mapa CREA los objetos y Juego los USA.
 * Si agregamos un fantasma nuevo, solo hay que registrarlo aquí.
 */
public class Mapa {
    // Los laberintos están dibujados con letras. Cada letra es una casilla:
    // X = pared, O = vacío, P = Pacman, ' ' (espacio) = punto, T = túnel
    // Fantasmas: r = Fantasma1 (rojo), b = Fantasma2 (azul), p = Fantasma3 (rosa), o = Fantasma4 (naranja),
    //            g = Fantasma5 (verde)
    // Los 5 fantasmas empiezan en el pasillo de arriba de la casa. La casa está cerrada
    // (es decoración): si tuviera puerta, los fantasmas que persiguen se quedarían
    // atrapados adentro dando vueltas.
    // Los 3 miden lo mismo (27 columnas × 24 filas) para que la ventana no cambie de tamaño.

    // MAPA 1: el clásico, con túneles en medio
    private String[] mapa1 = {
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX",
        "X            X            X",
        "X XXXX XXXXX X XXXXX XXXX X",
        "X XXXX XXXXX X XXXXX XXXX X",
        "X                         X",
        "X XXXX X XXXXXXXXX X XXXX X",
        "X      X     X     X      X",
        "XXXXXX XXXXX X XXXXX XXXXXX",
        "OOOOOX X g b r p o X XOOOOO",
        "OOOOOX X XXXXXXXXX X XOOOOO",
        "XXXXXX X XOOOOOOOX X XXXXXX",
        "T        XOXXXXXOX        T",
        "XXXXXX X XOOOOOOOX X XXXXXX",
        "OOOOOX X XXXXXXXXX X XOOOOO",
        "OOOOOX X           X XOOOOO",
        "XXXXXX X XXXXXXXXX X XXXXXX",
        "X            X            X",
        "X XXXX XXXXX X XXXXX XXXX X",
        "X   XX       P       XX   X",
        "XXX XX X XXXXXXXXX X XX XXX",
        "X      X     X     X      X",
        "X XXXXXXXXXX X XXXXXXXXXX X",
        "X                         X",
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX"
    };

    // MAPA 2: pasillos largos abajo, túneles en medio
    private String[] mapa2 = {
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX",
        "X     X             X     X",
        "X XXX X XXXX X XXXX X XXX X",
        "X XXX   X         X   XXX X",
        "X     X X XX X XX X X     X",
        "XXX X X             X X XXX",
        "X   X XXXX X X X XXXX X   X",
        "X X   X    X   X    X   X X",
        "X X XXX  g b r p o  XXX X X",
        "X X   X  XXXXXXXXX  X   X X",
        "X XXX X  XOOOOOOOX  X XXX X",
        "T     X  XOXXXXXOX  X     T",
        "XXXXX X  XOOOOOOOX  X XXXXX",
        "X     X  XXXXXXXXX  X     X",
        "X XXX X             X XXX X",
        "X   X X  XXX X XXX  X X   X",
        "XXX X        P        X XXX",
        "X   XXX  XXX X XXX  XXX   X",
        "X X                     X X",
        "X X XXXXXX XXXXX XXXXXX X X",
        "X X                     X X",
        "X XXXXXX XXXXXXXXX XXXXXX X",
        "X                         X",
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX"
    };

    // MAPA 3: dos pares de túneles (arriba y abajo)
    private String[] mapa3 = {
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX",
        "X                         X",
        "X XX XX XXXX X XXXX XX XX X",
        "T XX XX X         X XX XX T",
        "X       X XX X XX X       X",
        "XXXX XX             XX XXXX",
        "X    XX XXXX X XXXX XX    X",
        "X XX       X   X       XX X",
        "X XX XX  g b r p o  XX XX X",
        "X    XX  XXXXXXXXX  XX    X",
        "XXXX XX  XOOOOOOOX  XX XXXX",
        "X    XX  XOXXXXXOX  XX    X",
        "X XX     XOOOOOOOX     XX X",
        "X XX XX  XXXXXXXXX  XX XX X",
        "X    XX             XX    X",
        "XXXX XX XXXXX XXXXX XX XXXX",
        "X            P            X",
        "X XXXXX XXX XXX XXX XXXXX X",
        "T                         T",
        "X XX XXXXX XXXXX XXXXX XX X",
        "X XX                   XX X",
        "X XXXXX XXXXXXXXXXX XXXXX X",
        "X                         X",
        "XXXXXXXXXXXXXXXXXXXXXXXXXXX"
    };

    // Los 3 mapas juntos en un arreglo, para poder escoger uno al azar
    private String[][] mapas = {mapa1, mapa2, mapa3};

    // El mapa que se está usando en la partida actual (se escoge en cargar())
    private String[] tileMap;

    // Para escoger el mapa al azar
    private Random random = new Random();

    // Una imagen de pared por mapa, en el MISMO orden que el arreglo mapas:
    // imagenesPared[0] es para mapa1, imagenesPared[1] para mapa2, etc.
    private Image[] imagenesPared;

    // Tamaño de cada casilla en pixeles
    private int tamCasilla;

    // Imágenes (se cargan una sola vez)
    private Image imagenPared;      // la pared del mapa que tocó en esta partida
    private Image imagenFantasma1;
    private Image imagenFantasma2;
    private Image imagenFantasma3;
    private Image imagenFantasma4;
    private Image imagenFantasma5;
    private Image pacmanArriba;
    private Image pacmanAbajo;
    private Image pacmanIzquierda;
    private Image pacmanDerecha;

    // Los objetos que se crean al leer el mapa
    private ArrayList<Pared> paredes;
    private ArrayList<Punto> comida;
    private ArrayList<Fantasma> fantasmas;   // aquí caben Fantasma1 a 5 o cualquier otro Fantasma
    private ArrayList<Tunel> tuneles;
    private Pacman pacman;

    public Mapa(int tamCasilla) {
        this.tamCasilla = tamCasilla;

        // Cargamos las imágenes de la carpeta del paquete
        // Paredes: azul para el mapa 1, morada para el 2 y verde para el 3
        imagenesPared = new Image[] {
            cargarImagen("wall.png"),
            cargarImagen("wall2.png"),
            cargarImagen("wall3.png")
        };
        imagenFantasma1 = cargarImagen("redGhost.png");
        imagenFantasma2 = cargarImagen("blueGhost.png");
        imagenFantasma3 = cargarImagen("pinkGhost.png");
        imagenFantasma4 = cargarImagen("orangeGhost.png");
        imagenFantasma5 = cargarImagen("greenGhost.png");
        pacmanArriba = cargarImagen("pacmanUp.png");
        pacmanAbajo = cargarImagen("pacmanDown.png");
        pacmanIzquierda = cargarImagen("pacmanLeft.png");
        pacmanDerecha = cargarImagen("pacmanRight.png");
    }

    /**
     * Escoge un mapa al azar, lo lee casilla por casilla y crea un objeto por cada letra.
     * Se llama al empezar cada partida (por eso crea listas nuevas
     * y cada partida puede tocar un mapa distinto).
     */
    public void cargar() {
        // Escogemos uno de los mapas al azar (0, 1 o 2)
        // y usamos la imagen de pared que le corresponde (mismo número)
        int indice = random.nextInt(mapas.length);
        tileMap = mapas[indice];
        imagenPared = imagenesPared[indice];

        paredes = new ArrayList<>();
        comida = new ArrayList<>();
        fantasmas = new ArrayList<>();
        tuneles = new ArrayList<>();

        // Los personajes avanzan 1/4 de casilla por cuadro
        int paso = tamCasilla / 4;

        // Recorremos fila por fila y columna por columna
        for (int fila = 0; fila < tileMap.length; fila++) {
            for (int columna = 0; columna < tileMap[fila].length(); columna++) {
                char letra = tileMap[fila].charAt(columna);

                // Convertimos la casilla a pixeles
                int x = columna * tamCasilla;
                int y = fila * tamCasilla;

                if (letra == 'X') {
                    paredes.add(new Pared(imagenPared, x, y, tamCasilla));
                } else if (letra == ' ') {
                    // El punto mide 1/8 de la casilla y va centrado en ella
                    int tamPunto = tamCasilla / 8;
                    int margen = (tamCasilla - tamPunto) / 2;
                    comida.add(new Punto(x + margen, y + margen, tamPunto, 10));
                } else if (letra == 'T') {
                    tuneles.add(new Tunel(x, y, tamCasilla));
                } else if (letra == 'P') {
                    pacman = new Pacman(pacmanArriba, pacmanAbajo, pacmanIzquierda, pacmanDerecha,
                                        x, y, tamCasilla, paso);
                } else if (letra == 'r') {
                    // Se guarda en una lista de Fantasma aunque sea un Fantasma1 (polimorfismo)
                    fantasmas.add(new Fantasma1(imagenFantasma1, x, y, tamCasilla, paso));
                } else if (letra == 'b') {
                    fantasmas.add(new Fantasma2(imagenFantasma2, x, y, tamCasilla, paso));
                } else if (letra == 'p') {
                    fantasmas.add(new Fantasma3(imagenFantasma3, x, y, tamCasilla, paso));
                } else if (letra == 'o') {
                    fantasmas.add(new Fantasma4(imagenFantasma4, x, y, tamCasilla, paso));
                } else if (letra == 'g') {
                    fantasmas.add(new Fantasma5(imagenFantasma5, x, y, tamCasilla, paso));
                }
                // La 'O' no crea nada: es un espacio vacío sin punto
            }
        }

        // Ya que existen todos los túneles, los juntamos en parejas
        emparejarTuneles();
    }

    /**
     * Une cada túnel con el otro túnel que está en la MISMA fila.
     * Así, el de la izquierda manda al de la derecha y viceversa.
     */
    private void emparejarTuneles() {
        for (Tunel a : tuneles) {
            for (Tunel b : tuneles) {
                // Misma fila (misma y) pero no es el mismo túnel
                if (a != b && a.getY() == b.getY()) {
                    a.setDestino(b);
                }
            }
        }
    }

    // Carga una imagen que está en la misma carpeta (paquete) que las clases
    private Image cargarImagen(String nombre) {
        return new ImageIcon(getClass().getResource(nombre)).getImage();
    }

    // ===== Getters =====

    public ArrayList<Pared> getParedes() { return paredes; }
    public ArrayList<Punto> getComida() { return comida; }
    public ArrayList<Fantasma> getFantasmas() { return fantasmas; }
    public ArrayList<Tunel> getTuneles() { return tuneles; }
    public Pacman getPacman() { return pacman; }

    public int getTamCasilla() { return tamCasilla; }

    // Ancho y alto del tablero en pixeles (columnas o filas × tamaño de casilla).
    // Usamos mapas[0] porque la ventana se crea ANTES de escoger el mapa,
    // y como los 3 miden lo mismo, da igual cuál usemos para medir.
    public int getAnchoTablero() { return mapas[0][0].length() * tamCasilla; }
    public int getAltoTablero() { return mapas[0].length * tamCasilla; }
}