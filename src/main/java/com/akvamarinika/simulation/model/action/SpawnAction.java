package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.field.Field;

public class SpawnAction implements Action {
    private final EntitySpawn entitySpawn;
    private final SpawnTask spawnTask;

    public SpawnAction(EntitySpawn entitySpawn, SpawnTask spawnTask) {
        this.entitySpawn = entitySpawn;
        this.spawnTask = spawnTask;
    }

    @Override
    public void execute(Field field) {
        entitySpawn.spawn(field, spawnTask.entityClass(), spawnTask.count());
    }
}
