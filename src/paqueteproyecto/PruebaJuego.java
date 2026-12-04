package paqueteproyecto;

import javax.swing.JFrame;

public class PruebaJuego {
    public static void main(String[] args) {
        // ventana
        JFrame ventana = new JFrame("Pac Man");

        // se crea un JPanel que se dibuja dentro de la ventana
        Juego juego = new Juego();

        ventana.add(juego);                                       
        ventana.pack();                                            
        ventana.setLocationRelativeTo(null);                      
        ventana.setResizable(false);                              
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    
        ventana.setVisible(true);                                

        // Le damos el "foco" al juego para que reciba las teclas
        juego.requestFocus();
    }
}