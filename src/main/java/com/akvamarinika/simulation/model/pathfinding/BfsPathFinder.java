package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.Creature;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.*;

public class BfsPathFinder implements PathFinder{
    private static final List<Coordinate> SHIFT_COORDINATES = List.of(
            new Coordinate(1, 0),
            new Coordinate(-1, 0),
            new Coordinate(0, 1),
            new Coordinate(0, -1)
    );

    @Override
    public List<Coordinate> findPath(Field field, Coordinate startCoordinate, Creature creature){ //y=5 x=0
        Class<? extends Entity> target = creature.getTargetClass();
        Queue<Coordinate> coordinates = new ArrayDeque<>();
        Set<Coordinate> visited = new HashSet<>();
        Map<Coordinate, Coordinate> cameFrom = new HashMap<>();

        coordinates.add(startCoordinate);
        visited.add(startCoordinate);

        while (!coordinates.isEmpty()) {
            Coordinate current = coordinates.poll();
            Optional<Entity> entityOptional = field.getEntity(current);
            boolean isTarget = entityOptional.filter(target::isInstance).isPresent();
            //System.out.println("Creature: " + creature);
            //System.out.println("isTarget: " + isTarget);
            if (isTarget){ //прервать поиск
                return restorePath(cameFrom, current);
            }

            List<Coordinate> neighbors = getNeighbors(field, current, creature);
            for (Coordinate neighbor : neighbors) {
                if (!visited.contains(neighbor)){
                    coordinates.add(neighbor);
                    cameFrom.put(neighbor, current);
                    visited.add(neighbor);
                }
            }
        }
        return new ArrayList<>();
    }

    private List<Coordinate> getNeighbors(Field field, Coordinate current, Creature creature){
        List<Coordinate> neighbors = new ArrayList<>();
        //System.out.println("Creature: " + creature);
        //System.out.println("Coordinate: " + current);

        for (Coordinate shift : SHIFT_COORDINATES) {
            Coordinate neighbor = new Coordinate(current.x() + shift.x(), current.y() + shift.y());

            if (field.isWithinBounds(neighbor) && (isTarget(field, neighbor, creature) || isWalkable(field, neighbor, creature))){ // добавить проверку на занятые клетки
                //System.out.println("neighbor: " + neighbor);
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }

    private List<Coordinate> restorePath(Map<Coordinate, Coordinate> cameFrom, Coordinate target){
        List<Coordinate> path = new ArrayList<>();
        path.add(target);
        Coordinate current = cameFrom.get(target);

        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }

        Collections.reverse(path);
        return path;
    }

    private boolean isTarget(Field field, Coordinate coordinate, Creature creature){
        Class<? extends Entity> target = creature.getTargetClass();
        Optional<Entity> entityOptional = field.getEntity(coordinate);
        return entityOptional.filter(target::isInstance).isPresent();
    }

    private boolean isWalkable(Field field, Coordinate coordinate, Creature creature){
        Optional<Entity> entityOptional = field.getEntity(coordinate);
        if (entityOptional.isEmpty()) {
            return true;
        }

        Entity entity = entityOptional.get();
        return creature.canWalkOn(entity);
    }
}

