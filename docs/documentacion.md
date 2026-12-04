# Documentación del proyecto Pac-Man (POO)

Esta carpeta contiene los diagramas del proyecto final. Las funcionalidades nuevas desde el segundo avance son: **túneles**, **3 mapas al azar** y **5 fantasmas con comportamientos diferentes**.

---

## 1. Diagrama de clases

Muestra las 15 clases del proyecto y cómo se relacionan.

- `Elemento`, `Personaje` y `Fantasma` son **clases abstractas**: no se crean directamente, solo se heredan.
- **Herencia:** todo lo que aparece en el laberinto hereda de `Elemento`. Lo que se mueve hereda de `Personaje`, y los 5 fantasmas heredan de `Fantasma`.
- **Interfaces:** `Juego` implementa `ActionListener` (el ciclo del juego) y `KeyListener` (el teclado), y hereda de `JPanel`.
- **Composición:** `Juego` tiene un `Mapa`, y `Mapa` crea y guarda las paredes, puntos, túneles, a Pacman y a los fantasmas.
- **Clases nuevas:** `Tunel`, `Fantasma3`, `Fantasma4` y `Fantasma5`.

![Diagrama de clases](diagramas/clases.png)

---

## 2. Diagrama de flujo del juego

Muestra lo que pasa en cada vuelta del ciclo del juego, que se repite cada 50 milisegundos.

1. Al iniciar, `Mapa` escoge **uno de los 3 mapas al azar** y crea los objetos.
2. Se mueve Pacman y luego cada fantasma.
3. Se revisan los **túneles**: si Pacman cruza uno, sale por el otro lado y los fantasmas pierden su rastro 3 segundos.
4. Se revisan los choques con la comida y con los fantasmas.
5. Se dibuja todo y el ciclo vuelve a empezar.

Los pasos en morado usan **polimorfismo**: el juego llama al mismo método en todos los objetos y cada uno responde a su manera.

![Diagrama de flujo del juego](diagramas/flujo_ciclo.png)

---

## 3. Cómo se mueve un fantasma

Muestra el método `mover()` de la clase `Fantasma`, que es igual para los 5 fantasmas.

- Si el fantasma está **confundido** (porque Pacman cruzó un túnel), se mueve al azar.
- Si no, llama a `elegirDireccion()`, que cada fantasma escribe a su manera. Aquí está el **polimorfismo**:

| Fantasma | Color | Comportamiento |
|---|---|---|
| Fantasma1 | Rojo | Persigue directamente a Pacman |
| Fantasma2 | Azul | Se mueve al azar |
| Fantasma3 | Rosa | Va 4 casillas adelante de Pacman |
| Fantasma4 | Naranja | Persigue lejos, huye cerca |
| Fantasma5 | Verde | Patrulla las 4 esquinas |

Para agregar un fantasma nuevo solo se crea una clase que herede de `Fantasma` y escriba su `elegirDireccion()`. La clase `Juego` no cambia.

![Movimiento de un fantasma](diagramas/flujo_fantasma.png)
