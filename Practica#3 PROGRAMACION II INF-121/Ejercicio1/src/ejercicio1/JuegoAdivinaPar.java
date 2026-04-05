package ejercicio1;

/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class JuegoAdivinaPar extends JuegoAdivinaNumero{
    public JuegoAdivinaPar(int nroVidas) {
        super(nroVidas);
    }
    
    // Sobrescribimos el método validaNumero
    @Override
    public boolean validaNumero(int numero) {
        // Primero verifica que esté entre 0 y 10
        if (numero >= 0 && numero <= 10) {
            // Luego verifica que sea par
            if (numero % 2 == 0) {
                return true;
            } else {
                System.out.println("ERROR: El numero debe ser PAR (0, 2, 4, 6, 8, 10)");
                return false;
            }
        } else {
            System.out.println("Numero fuera de rango. Debe estar entre 0 y 10.");
            return false;
        }
    }

    
}
