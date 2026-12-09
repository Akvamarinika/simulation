package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.rule.MovementRule;

import java.util.*;

public abstract class AbstractPathFinder {
    private static final List<Coordinate> SHIFT_COORDINATES = List.of(
            new Coordinate(1, 0),
            new Coordinate(-1, 0),
            new Coordinate(0, 1),
            new Coordinate(0, -1)
    );

    protected List<Coordinate> restorePath(Map<Coordinate, Coordinate> cameFrom, Coordinate target) {
        List<Coordinate> path = new ArrayList<>();
        Coordinate parent = cameFrom.get(target);
        path.add(target);

        while (parent != null) {
            path.add(parent);
            parent = cameFrom.get(parent);
        }
        Collections.reverse(path);
        return path;
    }

    protected List<Coordinate> getNeighbors(Field field, Coordinate current, Class<? extends Entity> target, MovementRule movementRule) {
        List<Coordinate> nodes = new ArrayList<>();

        for (Coordinate shift : SHIFT_COORDINATES) {
            Coordinate neighbor = new Coordinate(current.x() + shift.x(), current.y() + shift.y());

            if (field.isWithinBounds(neighbor) && (isTarget(field, neighbor, target) || isWalkable(field, neighbor, movementRule))) {
                nodes.add(neighbor);
            }
        }
        return nodes;
    }

    protected boolean isTarget(Field field, Coordinate coordinate, Class<? extends Entity> target) {
        Optional<Entity> optionalEntity = field.getEntity(coordinate);
        return optionalEntity.filter(target::isInstance).isPresent();
    }

    protected boolean isWalkable(Field field, Coordinate coordinate, MovementRule movementRule) {
        Optional<Entity> optionalEntity = field.getEntity(coordinate);
        if (optionalEntity.isEmpty()) {
            return true;
        }

        Entity entity = optionalEntity.get();
        return movementRule.canWalkOn(entity);
    }
}
