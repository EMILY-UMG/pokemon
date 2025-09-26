package model;

import java.util.Random;

/**
 * Pikachu: tipo Eléctrico
 */
public class Pikachu extends Pokemon {
    public Pikachu() {
        super("Pikachu", type.ELECTRIC, 75);
        addAttack(new attack("Impactrueno", 0.9, (att, def) -> baseDamage(att, def, 12)));
        addAttack(new attack("Chispa", 0.85, (att, def) -> baseDamage(att, def, 18)));
        addAttack(new attack("Rayo", 0.70, (att, def) -> baseDamage(att, def, 26)));
    }

    private static int baseDamage(Pokemon att, Pokemon def, int base) {
        double multi = Pokemon.typeMultiplier(type.ELECTRIC, def.getType());
        int vari = new Random().nextInt(7);
        return (int) Math.round((base + vari) * multi);
    }
}
