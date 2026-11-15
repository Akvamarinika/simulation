package com.akvamarinika.simulation.model.action;

public class SpawnAction implements Action {
    private final EntitySpawn entitySpawn;
    private final SpawnTask spawnTask;

    public SpawnAction(EntitySpawn entitySpawn, SpawnTask spawnTask) {
        this.entitySpawn = entitySpawn;
        this.spawnTask = spawnTask;
    }

    @Override
    public void execute() {
        entitySpawn.spawn(spawnTask.entityClass(), spawnTask.count());
    }
}
