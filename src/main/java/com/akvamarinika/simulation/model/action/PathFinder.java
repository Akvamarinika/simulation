package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.Creature;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

@FunctionalInterface
public interface PathFinder {
    List<Coordinate> findPath(Field field, Coordinate startCoordinate, Creature creature);
}
