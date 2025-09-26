package model;

import java.util.Random;

/**
 * Bulbasaur: tipo Planta
 */
public class bulbasaur extends Pokemon {
    public bulbasaur() {
        super("Bulbasaur", type.GRASS, 85);
        addAttack(new attack("Placaje", 0.95, (att, def) -> baseDamage(att, def, 6)));
        addAttack(new attack("Látigo Cepa", 0.85, (att, def) -> baseDamage(att, def, 15)));
        addAttack(new attack("Polvo Venenoso", 0.70, (att, def) -> baseDamage(att, def, 22)));
    }

    private static int baseDamage(Pokemon att, Pokemon def, int base) {
        double multi = Pokemon.typeMultiplier(type.GRASS, def.getType());
        int vari = new Random().nextInt(5);
        return (int) Math.round((base + vari) * multi);
    }
}
