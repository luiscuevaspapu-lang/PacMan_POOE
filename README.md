# Pac-Man en Java (POO)

Versión del clásico Pac-Man hecha en Java con Swing, aplicando los conceptos de la Programación Orientada a Objetos.

**Autor:** [Tu nombre]  
**Materia:** Programación Orientada a Objetos  
**Escuela:** [Nombre de tu escuela]

## Objetivo

Desarrollar una versión de Pac-Man en Java aplicando abstracción, encapsulamiento, herencia, interfaces y polimorfismo, con un diseño que permita agregar nuevas funciones (como más fantasmas o mapas) sin modificar el código que ya funciona.

## Descripción

El jugador controla a Pac-Man con las flechas del teclado y debe comerse todos los puntos del laberinto sin que lo atrapen los fantasmas. Empieza con 3 vidas y pierde una cada vez que un fantasma lo toca. Gana si se come todos los puntos y pierde si se queda sin vidas.

## Funcionalidades

- Movimiento de Pac-Man con las flechas del teclado.
- **3 mapas distintos** que se escogen al azar en cada partida, cada uno con su color de paredes.
- **Túneles** en los bordes: si entras por un lado, sales por el otro.
- Al cruzar un túnel, los fantasmas **pierden el rastro** de Pac-Man durante 3 segundos.
- **5 fantasmas** con comportamientos diferentes:

| Fantasma | Color | Comportamiento |
|---|---|---|
| Fantasma1 | Rojo | Persigue directamente a Pac-Man |
| Fantasma2 | Azul | Se mueve al azar |
| Fantasma3 | Rosa | Va 4 casillas adelante de Pac-Man para cerrarle el paso |
| Fantasma4 | Naranja | Persigue cuando está lejos y huye cuando está cerca |
| Fantasma5 | Verde | Patrulla las 4 esquinas del mapa |

- Sistema de vidas y puntaje.
- Reinicio de la partida con cualquier tecla al ganar o perder.

## Conceptos de POO aplicados

- **Abstracción:** clases abstractas `Elemento`, `Personaje` y `Fantasma`, con métodos abstractos como `dibujar()`, `mover()` y `elegirDireccion()`.
- **Encapsulamiento:** todos los atributos son privados y se acceden con getters y setters.
- **Herencia:** `Elemento → Personaje → Fantasma → Fantasma1...Fantasma5`. También `Pared`, `Punto`, `Tunel` y `Pacman`. `Juego` hereda de `JPanel`.
- **Interfaces:** `Juego` implementa `ActionListener` (ciclo del juego) y `KeyListener` (teclado).
- **Polimorfismo:** el juego mueve a todos los fantasmas con `f.mover()` y dibuja todo con
