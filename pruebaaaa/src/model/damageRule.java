package model;

/**
 * Interfaz funcional para reglas de daño (usada con lambdas).
 */
@FunctionalInterface
public interface damageRule {
    /**
     * Calcula el daño causado de un atacante a un defensor.
     *
     * @param attacker El Pokémon que ataca
     * @param defender El Pokémon que recibe el daño
     * @return Daño como número entero
     */
    int apply(Pokemon attacker, Pokemon defender);
}
