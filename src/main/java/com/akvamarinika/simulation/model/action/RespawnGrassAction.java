package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.field.FieldUtils;

public class RespawnGrassAction implements Action {
    private static final float GRASS_FACTOR = 0.25f;
    private static final int MAX_GRASS_PER_TURN = 7;
    private final EntitySpawn entitySpawn;

    public RespawnGrassAction(EntitySpawn entitySpawn) {
        this.entitySpawn = entitySpawn;
    }

    @Override
    public void execute(Field field) {
        int respawnCount = calculateGrassToSpawn(field);
        if (respawnCount > 0) {
            entitySpawn.spawn(field, Grass.class, respawnCount);
        }
    }

    private int calculateGrassToSpawn(Field field) {
        int currentCount = FieldUtils.countEntitiesBy(Grass.class, field);
        int maxCount = Math.round(FieldUtils.calculateArea(field) * GRASS_FACTOR);
        int missingCount = Math.max(0, maxCount - currentCount);
        return Math.min(missingCount, MAX_GRASS_PER_TURN);
    }
}
