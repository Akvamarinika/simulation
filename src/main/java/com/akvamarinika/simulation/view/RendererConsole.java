package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.*;

public class RendererConsole implements Renderer {
    private static final String GROUND = "🟫 ";
    private static final String RESET = "\u001B[0m\n";
    private static final String SAND_BACKGROUND = "\u001B[48;5;186m";

    private final Map<Class<? extends Entity>, String> sprites = new HashMap<>();

    public RendererConsole() {
        initEmojiSprite();
    }

    public void render(Field field, int moveCounter){
        displayField(field);
        displayCreaturesInfo(field);
        displayMoveCounter(moveCounter);
    }

    private void displayField(Field field) {
        StringBuilder sb = new StringBuilder(field.size());
        for (int y = 0; y < field.getHeight(); y++) {
            for (int x = 0; x < field.getWidth(); x++) {
                Coordinate coordinate = new Coordinate(x, y);
                String sprite = field.getEntity(coordinate)
                        .map(entity -> sprites.get(entity.getClass()))
                        .orElse(GROUND);
                if (x == field.getWidth() - 1) {
                    sprite = sprite.trim();
                }
                sb.append(SAND_BACKGROUND);
                sb.append(sprite);
            }
            sb.append(RESET);
        }

        System.out.println(sb);
    }

    private void displayMoveCounter(int counter) {
        System.out.printf("Текущий ход: %d%n", counter);
    }

    private void initEmojiSprite() {
        sprites.put(Herbivore.class, "🐑 ");
        sprites.put(Predator.class, "🐆 ");
        sprites.put(Grass.class, "🌱 ");
        sprites.put(Rock.class, "🏔️ ");
        sprites.put(Tree.class, "🏝️ ");
    }

    private void displayCreaturesInfo(Field field) {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        StringBuilder sb = new StringBuilder("--- Состояние существ ---\n");
        for (Creature creature : creatures) {
            Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
            optionalCoordinate
                    .ifPresent(coordinate -> sb.append(formatCreatureInfo(creature, coordinate)).append("\n"));
        }

        System.out.println(sb);
    }

    private String formatCreatureInfo(Creature creature, Coordinate coordinate) {
        int health = creature.getHealth();
        int satiety = creature.getSatiety();
        Class<? extends Creature> clazz = creature.getClass();
        return String.format("%s %s %s HP: %d, Satiety: %d",
                sprites.get(clazz),
                clazz.getSimpleName(),
                coordinate,
                health,
                satiety);
    }
}
