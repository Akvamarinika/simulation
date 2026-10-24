package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.Random;

public class SpawnAction implements Action {
    private final float LOAD_FACTOR = 0.75f;
    private final Random random = new Random();
    private final Field field;
    private final EntityFactory entityFactory;
    private final SpawnTask spawnTask;

    public SpawnAction(Field field, EntityFactory entityFactory, SpawnTask spawnTask) {
        this.field = field;
        this.entityFactory = entityFactory;
        this.spawnTask = spawnTask;
    }

    @Override
    public void execute() {
        int counter = 0;
        while (counter < spawnTask.count()) {
            Coordinate randomCoordinate = getRandom();
            Entity entity = entityFactory.create(spawnTask.entityClass());
            field.set(randomCoordinate, entity);
            counter++;
        }
    }

    private Coordinate getRandom() {
        if (field.countEntities() >= (float) field.size() * LOAD_FACTOR) {
            System.err.println("Field is 75% loaded");
        }

        while (true) {
            int x = random.nextInt(field.getWidth());
            int y = random.nextInt(field.getHeight());
            Coordinate coordinate = new Coordinate(x, y);

            if (field.isValid(coordinate)) {
                return coordinate;
            }
        }
    }
}
