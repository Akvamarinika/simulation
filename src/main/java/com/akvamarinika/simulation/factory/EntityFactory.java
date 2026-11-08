package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.entity.*;

import java.util.HashMap;
import java.util.Map;

public class EntityFactory {
    private final Map<Class<? extends Entity>, Entity> entities = new HashMap<>();

    public EntityFactory() {
        entities.put(Herbivore.class, new Herbivore(1, 100));
        entities.put(Predator.class, new Predator(1, 100));
        entities.put(Grass.class, new Grass());
        entities.put(Rock.class, new Rock());
        entities.put(Tree.class, new Tree());
    }

    public Entity create(Class<? extends Entity> clazz) {
        if (entities.containsKey(clazz)) {
            return entities.get(clazz);
        }

        throw new IllegalArgumentException(String.format("Unsupported entity type: %s", clazz.getSimpleName()));
    }
}
