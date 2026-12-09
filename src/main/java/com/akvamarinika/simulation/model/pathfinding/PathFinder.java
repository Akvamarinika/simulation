package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.rule.MovementRule;

import java.util.List;

@FunctionalInterface
public interface PathFinder {
    List<Coordinate> find(Field field, Coordinate start, Class<? extends Entity> target, MovementRule movementRule);
}
