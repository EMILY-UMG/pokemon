package game;

import exeptions.attackMissedException;
import model.Attack;
import model.Pokemon;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que orquesta la batalla por turnos y acumula eventos.
 */
public class battle {

    public static class Event {
        public final String actor; // "Jugador" o "CPU" + nombre
        public final String attackName;
        public final int damage;
        public final boolean hit;

        public Event(String actor, String attackName, int damage, boolean hit) {
            this.actor = actor;
            this.attackName = attackName;
            this.damage = damage;
            this.hit = hit;
        }

        @Override
        public String toString() {
            return String.format("%s usó %s -> %s daño (%s)", actor, attackName, damage, hit ? "ACERTÓ" : "FALLÓ");
        }
    }

    private final logger logger;
    private final List<Event> events = new ArrayList<>();
    private final Random rand = new Random();

    public battle(logger logger) {
        this.logger = logger;
    }

    public List<Event> getEvents() {
        return events;
    }

    /**
     * Ejecuta un ataque del atacante contra el defensor.
     * Devuelve true si el defensor quedó debilitado.
     */
    public boolean makeAttack(Pokemon attacker, Pokemon defender, Attack attack) {
        try {
            int damage = attack.execute(attacker, defender);
            int newHp = defender.getCurrentHp() - damage;
            defender.setCurrentHp(newHp);
            events.add(new Event(attacker.getOwnerName() + " - " + attacker.getName(), attack.getName(), damage, true));
            logger.log(String.format("%s atacó con %s y causó %d daño. %s ahora tiene %d HP.",
                    attacker.getOwnerName(), attack.getName(), damage, defender.getName(), defender.getCurrentHp()));
            return !defender.isAlive();
        } catch (attackMissedException e) {
            events.add(new Event(attacker.getOwnerName() + " - " + attacker.getName(), attack.getName(), 0, false));
            logger.log(e.getMessage());
            return false;
        }
    }

    /**
     * Elección de ataque de la CPU: prioriza precisión y elige al azar entre los mejores.
     */
    public Attack cpuChooseAttack(Pokemon cpu) {
        List<Attack> attacks = new ArrayList<>(cpu.getAttacks());
        // ordenamos por precision descendente y tomamos top 2 para elegir aleatorio
        List<Attack> top = attacks.stream()
                .sorted(Comparator.comparingDouble(Attack::getPrecision).reversed())
                .limit(2)
                .collect(Collectors.toList());
        return top.get(rand.nextInt(top.size()));
    }

    /**
     * Imprime resumen estadístico con Streams:
     * - total de fallos
     * - top 3 golpes más fuertes
     * - promedio de daño (solo aciertos)
     * - conteo de eventos por actor
     */
    public void printSummary() {
        logger.log("\n--- RESUMEN DE LA BATALLA ---");

        long totalMisses = events.stream().filter(e -> !e.hit).count();
        logger.log("Total de fallos: " + totalMisses);

        List<Event> topHits = events.stream()
                .filter(e -> e.hit)
                .sorted(Comparator.comparingInt((Event e) -> e.damage).reversed())
                .limit(3)
                .collect(Collectors.toList());

        logger.log("Top 3 golpes más fuertes:");
        if (topHits.isEmpty()) {
            logger.log("  No hubo golpes acertados.");
        } else {
            topHits.forEach(e -> logger.log("  " + e.toString()));
        }

        double avgDamage = events.stream()
                .filter(e -> e.hit)
                .mapToInt(e -> e.damage)
                .average()
                .orElse(0.0);

        logger.log(String.format("Promedio de daño (solo aciertos): %.2f", avgDamage));

        Map<String, Long> countByActor = events.stream()
                .collect(Collectors.groupingBy(e -> e.actor, Collectors.counting()));

        logger.log("Conteo de eventos por actor:");
        countByActor.forEach((actor, cnt) -> logger.log("  " + actor + " -> " + cnt));

        logger.log("--- FIN RESUMEN ---\n");
    }
}
