package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.entity.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class EntityFactory {
    private final Map<Class<? extends Entity>, Supplier<Entity>> suppliers = new HashMap<>();

    public EntityFactory() {
        suppliers.put(Herbivore.class, () -> new Herbivore(1, 100));
        suppliers.put(Predator.class, () -> new Predator(1, 100));
        suppliers.put(Grass.class, Grass::new);
        suppliers.put(Rock.class, Rock::new);
        suppliers.put(Tree.class, Tree::new);
    }

    public Entity create(Class<? extends Entity> clazz) {
        if (suppliers.containsKey(clazz)) {
            return suppliers.get(clazz).get();
        }

        throw new IllegalArgumentException(String.format("Unsupported entity type: %s", clazz.getSimpleName()));
    }
}
