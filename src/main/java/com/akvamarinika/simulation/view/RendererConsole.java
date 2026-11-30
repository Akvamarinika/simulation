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
import java.util.concurrent.atomic.AtomicBoolean;

public class RendererConsole implements Renderer {
    private static final String GROUND = "🟫 ";
    private static final String RESET = "\u001B[0m\n";
    private static final String CLEAR_SCREEN = "\u001B[2J\u001B[H";
    private static final String SAND_BACKGROUND = "\u001B[48;5;186m";

    private final Message message;
    private final Map<Class<? extends Entity>, String> sprites = new HashMap<>();
    private final AtomicBoolean showCreaturesInfo = new AtomicBoolean(true);

    public RendererConsole(Message message) {
        this.message = message;
        initEmojiSprite();
    }

    public void render(Field field, int moveCounter) {
        displayField(field);
        if (showCreaturesInfo.get()) {
            displayCreaturesInfo(field);
        }
        displayMoveCounter(moveCounter);
    }

    public void toggleCreaturesInfo() {
        showCreaturesInfo.set(!showCreaturesInfo.get());
    }

    public void displayWelcomeMessage() {
        String text = message.welcomeMessage();
        System.out.printf(text);
    }

    public void displayUnknownCommand() {
        String text = message.unknownCommand();
        System.out.printf(text);
    }

    private void displayField(Field field) {
        System.out.print(CLEAR_SCREEN);
        int height = field.getHeight();
        int width = field.getWidth();
        StringBuilder sb = new StringBuilder(field.size());

        for (int y = 0; y < height; y++) {
            sb.append(SAND_BACKGROUND);
            for (int x = 0; x < width; x++) {
                String sprite = getSprite(field, new Coordinate(x, y));
                String normalizeSprite = normalizeSprite(sprite, x, width);
                sb.append(normalizeSprite);
            }
            sb.append(RESET);
        }

        System.out.println(sb);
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

    private void displayMoveCounter(int counter) {
        String text = message.moveCounter(counter);
        System.out.printf(text);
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
        StringBuilder sb = new StringBuilder(message.creaturesStatusHeader());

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
        return message.creatureInfo(
                sprites.get(clazz),
                clazz.getSimpleName(),
                coordinate,
                health,
                satiety);
    }
}
