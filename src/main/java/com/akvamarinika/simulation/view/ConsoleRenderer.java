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

public class ConsoleRenderer implements Renderer {
    private static final String GROUND = "🟫 ";
    private static final String RESET = "\u001B[0m\n";
    private static final String CURSOR_HOME = "\u001B[H";
    private static final String CLEAR_BELOW = "\u001B[J";
    private static final String CLEAR_LINE_END = "\u001B[K";
    private static final String SAND_BACKGROUND = "\u001B[48;5;186m";

    private final Message message;
    private final Map<Class<? extends Entity>, String> sprites = new HashMap<>();

    public ConsoleRenderer(Message message) {
        this.message = message;
        initEmojiSprite();
    }

    public void renderField(Field field, int moveCounter) {
        System.out.print(CLEAR_BELOW);
        StringBuilder frame = new StringBuilder();
        frame.append(CURSOR_HOME);
        appendField(field, frame);

        //renderCreaturesInfo(isShowCreaturesInfo, field, frame);

        appendMoveCounter(moveCounter, frame);
        frame.append(CLEAR_BELOW);
        System.out.print(frame);
        System.out.flush();
    }

   public void renderCreaturesInfo(boolean isShowCreaturesInfo, Field field) {
        if (isShowCreaturesInfo) {
            StringBuilder frame = appendCreaturesInfo(field);
            System.out.println(frame);
        }
    }

    public void renderWelcomeMessage() {
        String text = message.welcomeMessage();
        System.out.printf(text);
    }

    public void renderUnknownCommand() {
        String text = message.unknownCommand();
        System.out.printf(text);
    }

    private void appendField(Field field, StringBuilder frame) {
        int height = field.getHeight();
        int width = field.getWidth();

        for (int y = 0; y < height; y++) {
            frame.append(SAND_BACKGROUND);
            for (int x = 0; x < width; x++) {
                String sprite = getSprite(field, new Coordinate(x, y));
                String normalizeSprite = normalizeSprite(sprite, x, width);
                frame.append(normalizeSprite);
            }
            frame.append(RESET);
        }

    }

    private String getSprite(Field field, Coordinate coordinate) {
        Optional<Entity> entity = field.getEntity(coordinate);
        if (entity.isEmpty()) {
            return GROUND;
        }
        return sprites.getOrDefault(entity.get().getClass(), GROUND);
    }

    private String normalizeSprite(String sprite, int x, int width) {
        if (x == width - 1) {
            sprite = sprite.trim();
        }
        return sprite;
    }

    private void appendMoveCounter(int counter, StringBuilder frame) {
        String text = message.moveCounter(counter);
        frame.append(text)
                .append(CLEAR_LINE_END)
                .append("\n");
    }

    private void initEmojiSprite() {
        sprites.put(Herbivore.class, "🐑 ");
        sprites.put(Predator.class, "🐆 ");
        sprites.put(Grass.class, "🌱 ");
        sprites.put(Rock.class, "🏔️ ");
        sprites.put(Tree.class, "🏝️ ");
    }

    private StringBuilder appendCreaturesInfo(Field field) {
        StringBuilder frame = new StringBuilder();
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        frame.append(message.creaturesStatusHeader())
                .append(CLEAR_LINE_END)
                .append("\n");

        for (Creature creature : creatures) {
            Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
            optionalCoordinate
                    .ifPresent(coordinate -> frame
                            .append(formatCreatureInfo(creature, coordinate))
                            .append(CLEAR_LINE_END)
                            .append("\n"));
        }

        return frame;
    }

    private String formatCreatureInfo(Creature creature, Coordinate coordinate) {
        int health = creature.getHealth();
        int satiety = creature.getSatiety();
        Class<? extends Creature> clazz = creature.getClass();
        return message.creatureInfo(
                sprites.get(clazz),
                clazz.getSimpleName(),
                coordinate,
                health,
                satiety);
    }
}
