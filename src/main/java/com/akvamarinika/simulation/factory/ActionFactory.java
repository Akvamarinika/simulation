package com.akvamarinika.simulation.factory;

import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.pathfinding.PathFinder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ActionFactory {

    public List<Action> createInitActions(EntitySpawn entitySpawn, List<SpawnTask> spawnTasks) {
        Objects.requireNonNull(entitySpawn, "EntitySpawn must not be null");
        Objects.requireNonNull(spawnTasks, "Spawn tasks must not be null");

        List<Action> actions = new ArrayList<>(spawnTasks.size());
        for (SpawnTask task : spawnTasks) {
            actions.add(new SpawnAction(entitySpawn, task));
        }

        return actions;
    }

    public List<Action> createTurnActions(Field field, EntitySpawn entitySpawn, PathFinder pathFinder) {
        Objects.requireNonNull(field, "Field must not be null");
        Objects.requireNonNull(entitySpawn, "EntitySpawn must not be null");

        return List.of(
                new ResetTurnAction(field),
                new CreatureMovementAction(field, pathFinder),
                new RemoveDeadCreaturesAction(field),
                new RespawnGrassAction(field, entitySpawn),
                new HungerAction(field)
        );
    }
}
