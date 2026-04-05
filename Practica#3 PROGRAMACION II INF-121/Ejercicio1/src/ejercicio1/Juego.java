package ejercicio1;

/**
 *
 * @author Nivardo Roman Leon Dueñas Clase Juego;
 */
public class Juego {

    //a) Anada los atributos numeroDeVidas y record
    //ambos de tipo entero.
    protected int numeroDeVidas;
    protected int record;

    //constructor
    public Juego(int numeroDeVidas) {
        this.numeroDeVidas = numeroDeVidas;
        this.record = 0;
    }

    //b) Anada el metodo reiniciaPartida.
    public void reiniciarPartida() {
        System.out.println("Partida Reiniciada... vidas: " + numeroDeVidas);
    }

    //c) Anada el metodo actualizaRecord.
    public void actualizarRecord() {
        this.record += 10;
        System.out.println("record Actulizado..." + this.record + " puntos");
    }

    //d) Anada el metodo quitaVida.
    public boolean quitaVida() {
        numeroDeVidas--;
        if (numeroDeVidas > 0) {
            System.out.println("te quedan "+this.numeroDeVidas+" vidas");
            return true;
        }else{
            System.out.println("no te quedan mas vidas...");
            return false;
        }
        
    }
    
}
