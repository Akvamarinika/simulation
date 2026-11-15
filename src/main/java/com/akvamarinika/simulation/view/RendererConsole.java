package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.HashMap;
import java.util.Map;

public class RendererConsole implements Renderer {
    private static final String PLACEHOLDER_FIELD = "*  ";
    private static final String PREDATOR = "🐆 ";
    private static final String GROUND = "🟫 ";
    private static final String RESET = "\u001B[0m\n";
    private static final String SAND_BACKGROUND = "\u001B[48;5;186m";

    private final Map<Class<? extends Entity>, String> sprites = new HashMap<>();

    public RendererConsole() {
        initEmojiSprite();
    }

    public void displayField(Field field) {
        StringBuilder sb = new StringBuilder(field.size());
        for (int y = 0; y < field.getHeight(); y++) {
            for (int x = 0; x < field.getWidth(); x++) {
                Coordinate coordinate = new Coordinate(x, y);
                String sprite = field.getEntity(coordinate)
                                .map(entity -> sprites.get(entity.getClass()))
                                .orElse(GROUND);
                if (x == field.getWidth() - 1){
                    sprite = sprite.trim();
                }
                sb.append(SAND_BACKGROUND);
                sb.append(sprite);
            }
            sb.append(RESET);
        }

        System.out.println(sb);

    public void displayMoveCounter(int counter){
        System.out.printf("Текущий ход: %d%n", counter);
    }

    public void initEmojiSprite(){
        sprites.put(Herbivore.class, "🐑 ");
        sprites.put(Grass.class, "🌱 ");
        sprites.put(Rock.class, "🏔️ ");
        sprites.put(Tree.class, "🏝️ ");
    }
}
