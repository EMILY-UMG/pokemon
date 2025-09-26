package game;

import exeptions.invalidChoiceException;
import exeptions.invalidChoiceException;
import model.Attack;
import model.Pokemon;
import util.Pokedex;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase main: interacción por consola y orquestación completa.
 */
public class game {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        logger logger = new logger();
        Pokedex pokedex = new Pokedex();

        logger.log("=== Bienvenido al mini-juego POO - Batalla Pokémon (Consola) ===");
        System.out.print("Ingrese su nombre (nombre y apellido para evidencia): ");
        String playerName = scanner.nextLine().trim();
        while (playerName.isBlank()) {
            System.out.print("Por favor ingrese un nombre válido: ");
            playerName = scanner.nextLine().trim();
        }

        System.out.println("\nSelecciona tu Pokémon:");
        pokedex.getAll().forEach((id, poke) ->
                System.out.println(id + ". " + poke.getName() + " (" + poke.getType() + ") HP: " + poke.getMaxHp())
        );

        Pokemon playerPokemon = null;
        while (playerPokemon == null) {
            System.out.print("Ingrese el número de su elección: ");
            String line = scanner.nextLine();
            try {
                int choice = Integer.parseInt(line);
                playerPokemon = pokedex.getById(choice);
                if (playerPokemon == null) throw new invalidChoiceException("Opción fuera de rango.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: debe ingresar un número.");
            } catch (invalidChoiceException e) {
                System.out.println("Elección inválida: " + e.getMessage());
            }
        }
        playerPokemon.setOwnerName(playerName);

        // CPU elige aleatoriamente distinto
        List<Integer> keys = new ArrayList<>(pokedex.getAll().keySet());
        Pokemon cpuPokemon = null;
        Random r = new Random();
        while (cpuPokemon == null) {
            int id = keys.get(r.nextInt(keys.size()));
            Pokemon candidate = pokedex.getById(id);
            if (!candidate.getName().equals(playerPokemon.getName())) {
                cpuPokemon = candidate;
            }
        }
        cpuPokemon.setOwnerName("CPU");

        logger.log("\nHas elegido: " + playerPokemon);
        logger.log("CPU eligió: " + cpuPokemon + "\n");

        battle battle = new battle(logger);

        // Turnos: jugador primero
        boolean finished = false;
        while (!finished && playerPokemon.isAlive() && cpuPokemon.isAlive()) {
            // Mostrar ataques del jugador ordenados por nombre (Streams)
            List<Attack> playerAttacks = playerPokemon.getAttacks().stream()
                    .sorted(Comparator.comparing(a -> a.getName()))
                    .collect(Collectors.toList());

            System.out.println("\nTus ataques:");
            for (int i = 0; i < playerAttacks.size(); i++) {
                Attack a = playerAttacks.get(i);
                System.out.printf("%d) %s (prec: %.2f)\n", i + 1, a.getName(), a.getPrecision());
            }
            System.out.printf("HP - %s: %d / %d | %s: %d / %d\n",
                    playerPokemon.getName(), playerPokemon.getCurrentHp(), playerPokemon.getMaxHp(),
                    cpuPokemon.getName(), cpuPokemon.getCurrentHp(), cpuPokemon.getMaxHp());

            // Leer elección del jugador
            Attack chosen = null;
            while (chosen == null) {
                System.out.print("Elige ataque (número): ");
                String ln = scanner.nextLine();
                try {
                    int idx = Integer.parseInt(ln);
                    if (idx < 1 || idx > playerAttacks.size()) {
                        throw new invalidChoiceException("Índice fuera de rango");
                    }
                    chosen = playerAttacks.get(idx - 1);
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida, ingrese número.");
                } catch (invalidChoiceException e) {
                    System.out.println("Elección inválida: " + e.getMessage());
                }
            }

            // Ejecutar ataque jugador
            boolean cpuDead = battle.makeAttack(playerPokemon, cpuPokemon, chosen);
            if (cpuDead) {
                logger.log("¡Has debilitado al Pokémon de la CPU!");
                finished = true;
                break;
            }

            // CPU ataca si sigue vivo
            Attack cpuAttack = battle.cpuChooseAttack(cpuPokemon);
            logger.log("CPU está eligiendo ataque...");
            boolean playerDead = battle.makeAttack(cpuPokemon, playerPokemon, cpuAttack);
            if (playerDead) {
                logger.log("¡Tu Pokémon ha sido debilitado!");
                finished = true;
                break;
            }

            // Chequeo de empate (ambos sin vida): posible si el segundo ataque también debilita
            if (!playerPokemon.isAlive() && !cpuPokemon.isAlive()) {
                logger.log("Empate técnico: ambos Pokémon se debilitaron.");
                finished = true;
            }
        }

        // Resultado final
        logger.log("\n--- RESULTADO FINAL ---");
        if (playerPokemon.isAlive() && !cpuPokemon.isAlive()) {
            logger.log("¡Felicidades " + playerName + "! Ganaste la batalla.");
        } else if (!playerPokemon.isAlive() && cpuPokemon.isAlive()) {
            logger.log("Perdiste. ¡Mejor suerte la próxima!");
        } else {
            logger.log("Empate.");
        }

        // Resumen estadistico con streams (desde Battle)
        battle.printSummary();

        logger.log("Registro de la batalla (líneas):");
        logger.getMessages().forEach(s -> {}); // ya impresos
        logger.log("Juego finalizado. Guarda las evidencias (nombre ingresado, transcripción de consola).");
    }
}
