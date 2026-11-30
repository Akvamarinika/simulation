package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.Random;

public class EntitySpawn {
    private final float LOAD_FACTOR = 0.75f;
    private final Random random = new Random();
    private final Field field;
    private final EntityFactory entityFactory;

    public EntitySpawn(Field field, EntityFactory entityFactory) {
        this.field = field;
        this.entityFactory = entityFactory;
    }

    public int spawn (Class<? extends Entity> clazz, int count) {
        if (count < 0){
            throw new IllegalArgumentException("Spawn count cannot be negative: " + count);
        }

        int maxCount = Math.round(field.size() * LOAD_FACTOR);
        int availableCell = Math.max(0, maxCount - field.countEntities());
        int missingCount = Math.min(count, availableCell);
        if (missingCount < count) {
            System.err.printf("Field is 75%% loaded. %s will not be created.%n", clazz.getSimpleName());
            return 0; //TODO: подумать над обработкой
        }

        int counter = 0;
        while (counter != count) {
            Coordinate randomCoordinate = getRandom();
            Entity entity = entityFactory.create(clazz);
            field.set(randomCoordinate, entity);
            counter++;
        }

        return counter;
    }

    private Coordinate getRandom() {
        while (true) {
            int x = random.nextInt(field.getWidth());
            int y = random.nextInt(field.getHeight());
            Coordinate coordinate = new Coordinate(x, y);

            if (field.isCellAvailable(coordinate)) {
                return coordinate;
            }
        }
    }
}
