package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.field.FieldUtils;

import java.util.Objects;
import java.util.Random;

public class EntitySpawn {
    public static final float LOAD_FACTOR = 0.75f;
    private final Random random = new Random();
    private final Field field;
    private final EntityFactory entityFactory;

    public EntitySpawn(Field field, EntityFactory entityFactory) {
        this.field = field;
        this.entityFactory = entityFactory;
    }

    public void spawn (Class<? extends Entity> clazz, int count) {
        if (count < 0){
            throw new IllegalArgumentException("Spawn count cannot be negative: " + count);
        }

        Objects.requireNonNull(clazz, "Entity class must not be null");
        int maxCapacity = Math.round(FieldUtils.calculateArea(field) * LOAD_FACTOR);
        int availableCell = Math.max(0, maxCapacity - field.countEntities());
        int actualCount = Math.min(count, availableCell);

        for (int i = 0; i < actualCount; i++) {
            Coordinate randomCoordinate = getRandom();
            Entity entity = entityFactory.create(clazz);
            field.set(randomCoordinate, entity);
        }
    }

    private Coordinate getRandom() {
        while (true) {
            int x = random.nextInt(field.getWidth());
            int y = random.nextInt(field.getHeight());
            Coordinate coordinate = new Coordinate(x, y);

            if (isCellAvailable(coordinate, field)) {
                return coordinate;
            }
        }
    }

    private boolean isCellAvailable(Coordinate coordinate, Field field) {
        if (coordinate == null) {
            return false;
        }

        return field.isWithinBounds(coordinate) && field.isCellEmpty(coordinate);
    }
}
