package model;

import exeptions.attackMissedException;

import java.util.Random;

/**
 * Representa un ataque: nombre, precisión (0-1) y regla de daño (lambda).
 */
public class attack {
    private final String name;
    private final double precision; // 0.0 - 1.0
    private final damageRule damageRule;
    private final Random rand = new Random();

    public attack(String name, double precision, damageRule damageRule) {
        this.name = name;
        this.precision = Math.max(0, Math.min(1, precision));
        this.damageRule = damageRule;
    }

    public String getName() {
        return name;
    }

    public double getPrecision() {
        return precision;
    }

    /**
     * Intenta ejecutar el ataque: puede lanzar AttackMissedException
     * si la tirada de precisión falla.
     */
    public int execute(Pokemon attacker, Pokemon defender) throws attackMissedException {
        double roll = rand.nextDouble();
        if (roll > precision) {
            throw new attackMissedException(attacker.getOwnerName(), attacker.getName(), this.name);
        }
        return damageRule.apply(attacker, defender);
    }

    @Override
    public String toString() {
        return name + " (precisión: " + String.format("%.2f", precision) + ")";
    }
}
