package com.akvamarinika.simulation.model.field;

import com.akvamarinika.simulation.model.entity.Entity;

import java.util.*;

public class Field {
    private final int height;
    private final int width;
    private final Map<Coordinate, Entity> entities = new HashMap<>();

    public Field(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public Optional<Entity> getEntity(Coordinate coordinate){
        if (isWithinBounds(coordinate)){
            Entity entity = entities.get(coordinate);
            return Optional.ofNullable(entity);
        }

        throw new IllegalArgumentException(String.format("Coordinate is out of field bounds: %s", coordinate));
    }

    public Optional<Coordinate> getCoordinate(Entity other){
        for (Map.Entry<Coordinate, Entity> entry : entities.entrySet()){
            if (entry.getValue().equals(other)){
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();
    }

    public <T extends Entity> List<T> getEntitiesBy(Class<T> clazz){
        List<T> result = new ArrayList<>();
        for (Entity entity : entities.values()){
            if (clazz.isInstance(entity)){
                result.add(clazz.cast(entity));
            }
        }
        return result;
    }

    public <T extends Entity> List<Coordinate> getCoordinatesBy(Class<T> clazz){
        List<Coordinate> result = new ArrayList<>();
        for (Map.Entry<Coordinate, Entity> entry : entities.entrySet()){
            Entity entity = entry.getValue();
            if (clazz.isInstance(entity)){
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public void set(Coordinate coordinate, Entity entity){
        if (isWithinBounds(coordinate)){
            entities.put(coordinate, entity);
        }
    }

    public void remove(Coordinate coordinate, Entity entity){
        if (isWithinBounds(coordinate)){
            entities.remove(coordinate,entity);
        }

    }

    public boolean isValid(Coordinate coordinate){
        if (coordinate == null){
            return false;
        }

        return isWithinBounds(coordinate) && isCellEmpty(coordinate);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int size(){
        return width * height;
    }

    public int countEntities(){
        return entities.size();
    }

    public Map<Coordinate, Entity> getEntities() {
        return Collections.unmodifiableMap(entities);
    }

    public boolean isCellEmpty(Coordinate coordinate){
        return !entities.containsKey(coordinate);
    }

    public boolean isWithinBounds(Coordinate coordinate){
        boolean isXInBounds = coordinate.x() >= 0 && coordinate.x() < width;
        boolean isYInBounds = coordinate.y() >= 0 && coordinate.y() < height;
        return isXInBounds && isYInBounds;
    }
}
