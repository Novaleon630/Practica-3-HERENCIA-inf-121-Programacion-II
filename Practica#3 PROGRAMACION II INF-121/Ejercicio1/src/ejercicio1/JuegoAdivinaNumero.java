package ejercicio1;

import java.util.Scanner;

/**
 *
 * @author Nivardo Roman Leon Dueñas clase JuegoAdivinaNumero;
 */
//a) Se deriva de la clase Juego.
public class JuegoAdivinaNumero extends Juego {

    //b) Anada el atributo numeroAAdivinar de tipo entero.
    protected int numeroAdivinar;

    /*
    c) Agregue un constructor que tiene el 
    parametro numero de vidas, de tipo entero. 
    Este se lo pasara al constructor de la clase padre.
     */
    public JuegoAdivinaNumero(int nroVidas) {
        super(nroVidas);
    }

    //d) Agregue el metodo juega, 
    //que tendra la siguiente implementacion:
    public void juega() {
        super.reiniciarPartida();

        this.numeroAdivinar = (int) (Math.random() * 11);
        // Bucle principal del juego
        while (true) {
            // 3) Pide un número
            System.out.print("Adivina un numero entre 0 y 10: ");
            Scanner sc = new Scanner(System.in);
            int numeroTeclado = sc.nextInt();

            // USAMOS validaNumero aquí
            if (!validaNumero(numeroTeclado)) {
                System.out.println("Intento invalido...\n");
                continue; 
            }

            // 4a) Si es igual
            if (this.numeroAdivinar == numeroTeclado) {
                System.out.println("Acertaste!");
                super.actualizarRecord();
                break; // Sale del método
            } // 4b) Si es diferente
            else {
                System.out.println("Fallaste...");
                boolean sigueVivo = super.quitaVida();

                // 4c) Si aún tiene vidas
                if (sigueVivo) {
                    if (numeroTeclado < this.numeroAdivinar) {
                        System.out.println("El numero a adivinar es MAYOR.");
                    } else {
                        System.out.println("El numero a adivinar es MENOR.");
                    }
                    System.out.println("sigue intentando\n");
                } // 4d) Si no tiene vidas
                else {
                    System.out.println("El numero era: " + this.numeroAdivinar);
                    break; // Sale del método
                }
            }
        }
    }

    // NUEVO MÉTODO: validaNumero
    public boolean validaNumero(int numero) {
        if (numero >= 0 && numero <= 10) {
            return true;
        } else {
            System.out.println("Número fuera de rango. Debe estar entre 0 y 10.");
            return false;
        }
    }

    
}
