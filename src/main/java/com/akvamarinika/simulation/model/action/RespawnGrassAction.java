package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class RespawnGrassAction implements Action {
    private static final float GRASS_FACTOR = 0.25f;
    private static final int MAX_GRASS_PER_TURN = 1;
    private final Field field;
    private final EntitySpawn entitySpawn;

    public RespawnGrassAction(Field field, EntitySpawn entitySpawn) {
        this.entitySpawn = entitySpawn;
        this.field = field;
    }

    @Override
    public void execute() {
        int respawnCount = calculateGrassToSpawn();
        if (respawnCount > 0) {
            entitySpawn.spawn(Grass.class, respawnCount);
        }
    }

    private int calculateGrassToSpawn() {
        List<Grass> grasses = field.getEntitiesBy(Grass.class);
        int currentCount = grasses.size();
        int maxCount = Math.round(field.size() * GRASS_FACTOR);
        int missingCount = Math.max(0, maxCount - currentCount);
        return Math.min(missingCount, MAX_GRASS_PER_TURN);
    }
}
