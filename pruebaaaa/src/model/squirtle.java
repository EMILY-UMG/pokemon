package model;

import java.util.Random;

/**
 * Squirtle: tipo Agua
 */
public class squirtle extends Pokemon {
    public squirtle() {
        super("Squirtle", type.WATER, 90);
        addAttack(new attack("Pistola Agua", 0.95, (att, def) -> baseDamage(att, def, 7)));
        addAttack(new attack("Chorro", 0.85, (att, def) -> baseDamage(att, def, 16)));
        addAttack(new attack("Hidro Bomba", 0.65, (att, def) -> baseDamage(att, def, 28)));
    }

    private static int baseDamage(Pokemon att, Pokemon def, int base) {
        double multi = Pokemon.typeMultiplier(type.WATER, def.getType());
        int vari = new Random().nextInt(6);
        return (int) Math.round((base + vari) * multi);
    }
}
