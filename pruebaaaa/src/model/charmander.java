package model;

import java.util.Random;

/**
 * Charmander: tipo Fuego
 */
public class charmander extends Pokemon {
    public charmander() {
        super("Charmander", type.FIRE, 80);
        // ataques: basicos comunes y uno único
        addAttack(new attack("Arañazo", 0.95, (att, def) -> baseDamage(att, def, 8)));
        addAttack(new attack("Lanzallamas", 0.80, (att, def) -> baseDamage(att, def, 18)));
        addAttack(new attack("Garrapata Ígnea", 0.70, (att, def) -> baseDamage(att, def, 25)));
    }

    private static int baseDamage(Pokemon att, Pokemon def, int base) {
        double multi = Pokemon.typeMultiplier(type.FIRE, def.getType());
        // añade leve aleatoriedad
        int vari = new Random().nextInt(5); // 0-4
        return (int) Math.round((base + vari) * multi);
    }
}
