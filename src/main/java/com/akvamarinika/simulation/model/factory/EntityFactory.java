package com.akvamarinika.simulation.model.factory;

import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;
import com.akvamarinika.simulation.model.pathfinding.PathFinder;
import com.akvamarinika.simulation.model.rule.HerbivoreMovementRule;
import com.akvamarinika.simulation.model.rule.MovementRule;
import com.akvamarinika.simulation.model.rule.MovementStrategy;
import com.akvamarinika.simulation.model.rule.PredatorMovementRule;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class EntityFactory {
    private final static Class<? extends Entity> HERBIVORE_FOOD = Grass.class;
    private final static int HERBIVORE_SPEED = 1;
    private final static int HERBIVORE_HEALTH = 100;
    private final static int HERBIVORE_SATIETY = 100;

    private final static Class<? extends Entity> PREDATOR_FOOD = Herbivore.class;
    private final static int PREDATOR_SPEED = 2;
    private final static int PREDATOR_HEALTH = 100;
    private final static int PREDATOR_SATIETY = 100;
    private final Map<Class<? extends Entity>, Supplier<Entity>> suppliers = new HashMap<>();

    public EntityFactory(PathFinder pathFinder) {
        suppliers.put(Herbivore.class, () -> createHerbivore(pathFinder));
        suppliers.put(Predator.class, () -> createPredator(pathFinder));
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

    private Herbivore createHerbivore(PathFinder pathFinder) {
        MovementStrategy movementStrategy = createMovementStrategy(pathFinder, new HerbivoreMovementRule());
        return new Herbivore(HERBIVORE_FOOD, HERBIVORE_SPEED, HERBIVORE_HEALTH, HERBIVORE_SATIETY, movementStrategy);
    }

    private Predator createPredator(PathFinder pathFinder) {
        MovementStrategy movementStrategy = createMovementStrategy(pathFinder, new PredatorMovementRule());
        return new Predator(PREDATOR_FOOD, PREDATOR_SPEED, PREDATOR_HEALTH, PREDATOR_SATIETY, movementStrategy);
    }

    private MovementStrategy createMovementStrategy(PathFinder pathFinder, MovementRule movementRule) {
        return new MovementStrategy(pathFinder, movementRule);
    }
}
