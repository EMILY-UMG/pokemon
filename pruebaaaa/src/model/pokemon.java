package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta Pokemon. Subclases concretas establecerán ataques y tipo.
 */
public abstract class Pokemon {
    private final String name;     // ejemplo: "Charmander"
    private final type type;
    private final int maxHp;
    private int currentHp;
    private final List<attack> attacks = new ArrayList<>();
    private String ownerName = "CPU"; // nombre del entrenador (Jugador o CPU)

    protected Pokemon(String name, type type, int maxHp) {
        this.name = name;
        this.type = type;
        this.maxHp = Math.max(1, maxHp);
        this.currentHp = this.maxHp;
    }

    public String getName() {
        return name;
    }

    public type getType() {
        return type;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int hp) {
        this.currentHp = Math.max(0, Math.min(maxHp, hp));
    }

    public List<attack> getAttacks() {
        return attacks;
    }

    public void addAttack(attack a) {
        attacks.add(a);
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName != null && !ownerName.isBlank()) {
            this.ownerName = ownerName;
        }
    }

    /**
     * Utilidad: calcula multiplicador de tipo (simple)
     */
    public static double typeMultiplier(type attacker, type defender) {
        if (attacker == type.FIRE && defender == type.GRASS) return 1.5;
        if (attacker == type.GRASS && defender == type.WATER) return 1.5;
        if (attacker == type.WATER && defender == type.FIRE) return 1.5;
        if (attacker == type.ELECTRIC && defender == type.WATER) return 1.5;

        // desventaja
        if (attacker == type.FIRE && defender == type.WATER) return 0.8;
        if (attacker == type.WATER && defender == type.GRASS) return 0.8;
        if (attacker == type.GRASS && defender == type.FIRE) return 0.8;
        if (attacker == type.WATER && defender == type.ELECTRIC) return 0.8;

        return 1.0;
    }

    @Override
    public String toString() {
        return name + " [" + type + "] HP: " + currentHp + "/" + maxHp;
    }
}
