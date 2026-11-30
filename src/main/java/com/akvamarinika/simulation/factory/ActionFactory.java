package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;
import com.akvamarinika.simulation.model.entity.creature.Predator;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.environment.Rock;
import com.akvamarinika.simulation.model.entity.environment.Tree;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class ActionFactory {
    private static final int DEFAULT_COUNT_HERBIVORE = 1;
    private static final int DEFAULT_COUNT_PREDATOR = 1;
    private static final int DEFAULT_COUNT_GRASS = 5;
    private static final int DEFAULT_COUNT_ROCK = 8;
    private static final int DEFAULT_COUNT_TREE = 8;

    public List<Action> createInitActions(EntitySpawn entitySpawn) {
        return List.of(
                createSpawnAction(entitySpawn, Herbivore.class, DEFAULT_COUNT_HERBIVORE),
                createSpawnAction(entitySpawn, Predator.class, DEFAULT_COUNT_PREDATOR),
                createSpawnAction(entitySpawn, Grass.class, DEFAULT_COUNT_GRASS),
                createSpawnAction(entitySpawn, Rock.class, DEFAULT_COUNT_ROCK),
                createSpawnAction(entitySpawn, Tree.class, DEFAULT_COUNT_TREE)
        );
    }

    public List<Action> createTurnActions(Field field, EntitySpawn entitySpawn) {
        return List.of(
                new ResetTurnAction(field),
                new CreatureMovementAction(field),
                new RemoveDeadCreaturesAction(field),
                new RespawnGrassAction(field, entitySpawn),
                new HungerAction(field)
        );
    }

    private SpawnAction createSpawnAction(EntitySpawn entitySpawn, Class<? extends Entity> clazz, int count) {
        return new SpawnAction(entitySpawn, new SpawnTask(clazz, count));
    }
}
