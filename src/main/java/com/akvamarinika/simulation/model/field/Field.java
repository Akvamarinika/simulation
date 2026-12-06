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
        validateBounds(coordinate);
        Entity entity = entities.get(coordinate);
        return Optional.ofNullable(entity);
    }

    public void set(Coordinate coordinate, Entity entity){
        Objects.requireNonNull(entity, "Entity must not be null");
        validateBounds(coordinate);
        entities.put(coordinate, entity);

    }

    public void remove(Coordinate coordinate){
        Objects.requireNonNull(coordinate, "Coordinate must not be null");
        validateBounds(coordinate);
        entities.remove(coordinate);
    }

    public void remove(Entity entity){
        Objects.requireNonNull(entity, "Entity must not be null");
        Optional<Coordinate> coordinateOptional = this.getCoordinate(entity);
        coordinateOptional.ifPresent(entities::remove);
    }

    public Optional<Coordinate> getCoordinate(Entity entity){
        Objects.requireNonNull(entity, "Entity must not be null");

        for (Map.Entry<Coordinate, Entity> entry : entities.entrySet()){
            if (entry.getValue().equals(entity)){
                return Optional.of(entry.getKey());
            }
        }

        return Optional.empty();
    }

    public List<Entity> getEntities() {
        return new ArrayList<>(entities.values());
    }

    public <T extends Entity> List<T> getEntitiesBy(Class<T> clazz) {
        Objects.requireNonNull(clazz, "Entity class must not be null");

        List<T> result = new ArrayList<>();
        for (Entity entity : this.getEntities()) {
            if (clazz.isInstance(entity)) {
                result.add(clazz.cast(entity));
            }
        }
        return result;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int countEntities(){
        return entities.size();
    }

    public boolean isCellEmpty(Coordinate coordinate){
        Objects.requireNonNull(coordinate, "Coordinate must not be null");
        return !entities.containsKey(coordinate);
    }

    public boolean isWithinBounds(Coordinate coordinate){
        Objects.requireNonNull(coordinate, "Coordinate must not be null");

        boolean isXInBounds = coordinate.x() >= 0 && coordinate.x() < width;
        boolean isYInBounds = coordinate.y() >= 0 && coordinate.y() < height;
        return isXInBounds && isYInBounds;
    }

    private void validateBounds(Coordinate coordinate){
        if (!isWithinBounds(coordinate)){
            throw new IllegalArgumentException("Coordinate is out of field bounds: " + coordinate);
        }
    }
}
