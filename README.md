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
- **Polimorfismo:** el juego mueve a todos los fantasmas con `f.mover()` y dibuja todo con `e.dibujar(g)` sin saber el tipo exacto de cada objeto. Para agregar un fantasma nuevo solo se crea una clase que herede de `Fantasma`; la clase `Juego` no cambia.

## Estructura del proyecto

```
src/paqueteproyecto/   Código fuente (.java) e imágenes del juego (.png)
docs/                  Diagramas, documentación y presentación
```

## Requisitos

- Java JDK 17 o superior.
- Eclipse IDE (recomendado) u otro IDE de Java.

## Instalación y ejecución

### En Eclipse
1. Descarga el repositorio: botón verde **Code → Download ZIP** y descomprímelo.
2. En Eclipse: **File → New → Java Project**, ponle un nombre y dale **Finish**.
3. Copia la carpeta `paqueteproyecto` (de `src/`) dentro de la carpeta `src` del proyecto nuevo, con todo e imágenes.
4. Clic derecho en el proyecto → **Refresh**.
5. Abre `PruebaJuego.java` y dale **Run**.

> Si el proyecto tiene `module-info.java`, debe incluir la línea `requires java.desktop;`.

### Desde la terminal
En la carpeta del proyecto:
```
javac -encoding UTF-8 -d bin src/paqueteproyecto/*.java
cp src/paqueteproyecto/*.png bin/paqueteproyecto/
java -cp bin paqueteproyecto.PruebaJuego
```
En Windows, cambia `cp` por `copy` y usa `\` en lugar de `/`.

## Controles

| Tecla | Acción |
|---|---|
| ↑ ↓ ← → | Mover a Pac-Man |
| Cualquier tecla | Empezar otra partida al ganar o perder |

## Diagramas

La explicación de cada diagrama está en [`docs/documentacion.md`](docs/documentacion.md).

### Diagrama de clases
![Diagrama de clases](docs/clases.png)

### Diagrama de flujo del juego
![Diagrama de flujo](docs/flujo_ciclo.png)

### Movimiento de un fantasma
![Movimiento de un fantasma](docs/flujo_fantasma.png)

## Presentación

La presentación final está en la carpeta [`docs`](docs).
