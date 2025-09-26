package exeptions;

/**
 * Lanzada cuando un ataque falla por precisión.
 */
public class attackMissedException extends Exception {
    public attackMissedException(String attackerOwner, String attackerPokemon, String attackName) {
        super(String.format("%s (%s) falló el ataque %s", attackerOwner, attackerPokemon, attackName));
    }
}
