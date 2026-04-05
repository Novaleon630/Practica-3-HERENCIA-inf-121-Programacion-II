package ejercicio1;

/**
 *
 * @author Nivardo Roman Leon Dueñas
 */
public class JuegoAdivinaImpar extends JuegoAdivinaNumero{
    
     public JuegoAdivinaImpar(int nroVidas) {
        super(nroVidas);
    }
    
    // Sobrescribimos el método validaNumero
    @Override
    public boolean validaNumero(int numero) {
        // Primero verifica que esté entre 0 y 10
        if (numero >= 0 && numero <= 10) {
            // Luego verifica que sea impar
            if (numero % 2 != 0) {
                return true;
            } else {
                System.out.println("ERROR: El numero debe ser IMPAR (1, 3, 5, 7, 9)");
                return false;
            }
        } else {
            System.out.println("numero fuera de rango. Debe estar entre 0 y 10.");
            return false;
        }
    }
}
