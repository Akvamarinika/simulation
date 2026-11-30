package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class EntityFactory {
    private final static int HERBIVORE_SPEED = 1;
    private final static int HERBIVORE_HEALTH = 100;
    private final static int HERBIVORE_SATIETY = 100;
    private final static int PREDATOR_SPEED = 2;
    private final static int PREDATOR_HEALTH = 100;
    private final static int PREDATOR_SATIETY = 100;
    private final Map<Class<? extends Entity>, Supplier<Entity>> suppliers = new HashMap<>();

    public EntityFactory() {
        suppliers.put(Herbivore.class, () -> new Herbivore(HERBIVORE_SPEED, HERBIVORE_HEALTH, HERBIVORE_SATIETY));
        suppliers.put(Predator.class, () -> new Predator(PREDATOR_SPEED, PREDATOR_HEALTH, PREDATOR_SATIETY));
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
