package com.akvamarinika.simulation.model.field;

import com.akvamarinika.simulation.model.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class FieldUtils {

    public static int calculateArea(Field field) {
        return field.getWidth() * field.getHeight();
    }

    public static <T extends Entity> List<Coordinate> getCoordinatesBy(Class<T> clazz, Field field) {
        Objects.requireNonNull(clazz, "Entity class must not be null");
        Objects.requireNonNull(field, "Field must not be null");

        List<T> entities = field.getEntitiesBy(clazz);
        List<Coordinate> result = new ArrayList<>();

        for (T entity : entities) {
            field.getCoordinate(entity)
                            .ifPresent(result::add);
        }
        return result;
    }

    public static <T extends Entity> int countEntitiesBy(Class<T> clazz, Field field) {
        Objects.requireNonNull(clazz, "Entity class must not be null");
        int count = 0;
        for (Entity entity : field.getEntities()) {
            if (clazz.isInstance(entity)) {
                count++;
            }
        }
        return count;
    }


}
