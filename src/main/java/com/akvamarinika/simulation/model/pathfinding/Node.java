package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.field.Coordinate;

public record Node(
        Coordinate coordinate,
        int cost,
        int priority
) { }
