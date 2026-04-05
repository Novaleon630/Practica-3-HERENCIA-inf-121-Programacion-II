package ejercicio1;
import java.util.*;
/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("===============================");
        System.out.println(" JUEGO 1: NUMERO NORMAL");
        System.out.println("===============================");
        JuegoAdivinaNumero juego1 = new JuegoAdivinaNumero(3);
        juego1.juega();
        
        System.out.println("\n==============================");
        System.out.println(" JUEGO 2: SOLO NUMEROS PARES");
        System.out.println("=================================");
        JuegoAdivinaPar juego2 = new JuegoAdivinaPar(3);
        juego2.juega();
        
        System.out.println("\n\n===========================");
        System.out.println(" JUEGO 3: SOLO NUMEROS IMPARES");
        System.out.println("===============================");
        JuegoAdivinaImpar juego3 = new JuegoAdivinaImpar(3);
        juego3.juega();
        
        
    }
    
}
