package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.field.FieldUtils;

public class RespawnGrassAction implements Action {
    private static final float GRASS_FACTOR = 0.25f;
    private static final int MAX_GRASS_PER_TURN = 7;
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
        int currentCount = FieldUtils.countEntitiesBy(Grass.class, field);
        int maxCount = Math.round(FieldUtils.calculateArea(field) * GRASS_FACTOR);
        int missingCount = Math.max(0, maxCount - currentCount);
        return Math.min(missingCount, MAX_GRASS_PER_TURN);
    }
}
