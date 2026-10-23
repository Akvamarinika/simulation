package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.Grass;
import com.akvamarinika.simulation.model.entity.Herbivore;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.HashMap;
import java.util.Map;

public class RendererConsole implements Renderer {
    private static final String PLACEHOLDER_FIELD = "*  ";
    private static final String ROCK = "🏔️ ";
    private static final String TREE = "🌳 ";
    private static final String PREDATOR = "🐆 ";
    private static final String GROUND = "🟫 ";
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
                sb.append(sprite);
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }

    public void initEmojiSprite(){
        sprites.put(Herbivore.class, "🐑 ");
        sprites.put(Grass.class, "🌱 ");
    }
}
