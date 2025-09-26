package exeptions;

/**
 * Lanzada cuando el usuario elige una opción inválida.
 */
public class invalidChoiceException extends Exception {
    public invalidChoiceException(String msg) {
        super(msg);
    }
}
