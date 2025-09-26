package util;

import model.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Pokedex simple que devuelve instancias frescas de los pokémon disponibles.
 */
public class Pokedex {
    private final Map<Integer, Pokemon> pokedex = new LinkedHashMap<>();

    public Pokedex() {
        pokedex.put(1, new charmander());
        pokedex.put(2, new squirtle());
        pokedex.put(3, new bulbasaur());
        pokedex.put(4, new Pikachu());
    }

    /**
     * Devuelve el mapa (uso para mostrar el menú de selección).
     */
    public Map<Integer, Pokemon> getAll() {
        return pokedex;
    }

    /**
     * Devuelve una nueva instancia del Pokémon según el id proporcionado.
     * Esto evita compartir el mismo objeto entre jugador y CPU (y problemas con HP).
     */
    public Pokemon getById(int id) {
        Pokemon p = pokedex.get(id);
        if (p == null) return null;
        switch (p.getName()) {
            case "Charmander": return new charmander();
            case "Squirtle": return new squirtle();
            case "Bulbasaur": return new bulbasaur();
            case "Pikachu": return new Pikachu();
            default: return null;
        }
    }
}
