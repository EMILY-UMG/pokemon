package game;

import java.util.ArrayList;
import java.util.List;

/**
 * Logger simple que almacena eventos de la batalla (como strings).
 * Usamos esto además del Battle.eventList para evidencias.
 */
public class logger {
    private final List<String> messages = new ArrayList<>();

    public void log(String s) {
        messages.add(s);
        System.out.println(s); // tambien imprimir en consola
    }

    public List<String> getMessages() {
        return messages;
    }
}
