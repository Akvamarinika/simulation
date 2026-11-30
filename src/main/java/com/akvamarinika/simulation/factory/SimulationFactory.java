package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.controller.Simulation;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;
import com.akvamarinika.simulation.view.RendererConsole;

import java.util.List;

public class SimulationFactory {
    private static final int FIELD_HEIGHT = 10;
    private static final int FIELD_WIDTH = 10;

    private static final int DEFAULT_COUNT_HERBIVORE = 1;
    private static final int DEFAULT_COUNT_PREDATOR = 1;
    private static final int DEFAULT_COUNT_GRASS = 5;
    private static final int DEFAULT_COUNT_ROCK = 8;
    private static final int DEFAULT_COUNT_TREE = 8;

    public Simulation create() {
        SimulationContext context = createSimulationContext();
        return new Simulation(context);
    }

    private SimulationContext createSimulationContext() {
        Field field = createField();
        List<SpawnTask> initialTasks = createSpawnTasks();
        validateCapacity(field, initialTasks);

        Renderer renderer = createRenderer();
        EntityFactory entityFactory = createEntityFactory();
        EntitySpawn entitySpawn = createEntitySpawn(field, entityFactory);

        ActionFactory actionFactory = createActionFactory();
        List<Action> initActions = actionFactory.createInitActions(entitySpawn, initialTasks);
        List<Action> turnActions = actionFactory.createTurnActions(field, entitySpawn);

        return SimulationContext.builder()
                .field(field)
                .renderer(renderer)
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

        int maxCapacity = Math.round(field.size() * EntitySpawn.LOAD_FACTOR);
        if (totalEntities > maxCapacity) {
            throw new IllegalArgumentException(
                    String.format("Initial entities %d exceed field capacity limit %d", totalEntities, maxCapacity)
            );
        }
    }

    private ActionFactory createActionFactory() {
        return new ActionFactory();
    }

    private Field createField() {
        return new Field(FIELD_HEIGHT, FIELD_WIDTH);
    }

    private EntityFactory createEntityFactory() {
        return new EntityFactory();
    }

    private EntitySpawn createEntitySpawn(Field field, EntityFactory entityFactory) {
        return new EntitySpawn(field, entityFactory);
    }

    private Renderer createRenderer() {
        return new RendererConsole();
    }
}
