package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.Simulation;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.field.FieldUtils;
import com.akvamarinika.simulation.model.pathfinding.AstarPathFinder;
import com.akvamarinika.simulation.model.pathfinding.PathFinder;

import java.util.List;

public class SimulationFactory {
    private static final int FIELD_HEIGHT = 20;
    private static final int FIELD_WIDTH = 20;

    private static final int DEFAULT_COUNT_HERBIVORE = 25;
    private static final int DEFAULT_COUNT_PREDATOR = 5;
    private static final int DEFAULT_COUNT_GRASS = 90;
    private static final int DEFAULT_COUNT_ROCK = 25;
    private static final int DEFAULT_COUNT_TREE = 25;

    public Simulation create() {
        SimulationContext context = createSimulationContext();
        return new Simulation(context);
    }

    private SimulationContext createSimulationContext() {
        Field field = createField();
        List<SpawnTask> initialTasks = createSpawnTasks();
        validateCapacity(field, initialTasks);

        PathFinder pathFinder = createPathFinder();
        EntityFactory entityFactory = createEntityFactory(pathFinder);
        EntitySpawn entitySpawn = createEntitySpawn(field, entityFactory);

        ActionFactory actionFactory = createActionFactory();
        List<Action> initActions = actionFactory.createInitActions(entitySpawn, initialTasks);
        List<Action> turnActions = actionFactory.createTurnActions(field, entitySpawn);

        return SimulationContext.builder()
                .field(field)
                .initActions(initActions)
                .turnActions(turnActions)
                .build();
    }

    private List<SpawnTask> createSpawnTasks() {
        return List.of(
                new SpawnTask(Herbivore.class, DEFAULT_COUNT_HERBIVORE),
                new SpawnTask(Predator.class, DEFAULT_COUNT_PREDATOR),
                new SpawnTask(Grass.class, DEFAULT_COUNT_GRASS),
                new SpawnTask(Rock.class, DEFAULT_COUNT_ROCK),
                new SpawnTask(Tree.class, DEFAULT_COUNT_TREE)
        );
    }

    private void validateCapacity(Field field, List<SpawnTask> initialTasks) {
        int totalEntities = 0;
        for (SpawnTask task : initialTasks) {
            totalEntities += task.count();
        }

        int maxCapacity = Math.round(FieldUtils.calculateArea(field) * EntitySpawn.LOAD_FACTOR);
        if (totalEntities > maxCapacity) {
            throw new IllegalArgumentException(
                    String.format("Initial entities %d exceed field capacity limit %d", totalEntities, maxCapacity)
            );
        }
    }

    private ActionFactory createActionFactory() {
        return new ActionFactory();
    }

    private PathFinder createPathFinder() {
        return new AstarPathFinder();
    }

    private Field createField() {
        return new Field(FIELD_HEIGHT, FIELD_WIDTH);
    }

    private EntityFactory createEntityFactory(PathFinder pathFinder) {
        return new EntityFactory(pathFinder);
    }

    private EntitySpawn createEntitySpawn(Field field, EntityFactory entityFactory) {
        return new EntitySpawn(field, entityFactory);
    }
}
