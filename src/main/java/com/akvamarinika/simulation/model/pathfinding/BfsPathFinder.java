package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.*;

public class BfsPathFinder extends AbstractPathFinder implements PathFinder {

    @Override
    public List<Coordinate> findPath(Field field, Coordinate startCoordinate, Creature creature) {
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

            if (isTarget) { //прервать поиск
                return restorePath(cameFrom, current);
            }

            List<Coordinate> neighbors = getNeighbors(field, current, creature);
            for (Coordinate neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    coordinates.add(neighbor);
                    cameFrom.put(neighbor, current);
                    visited.add(neighbor);
                }
            }
        }
        return List.of();
    }
}

