package com.akvamarinika.simulation.model.rule;

import com.akvamarinika.simulation.model.pathfinding.PathFinder;

public record MovementStrategy(PathFinder pathFinder, MovementRule movementRule) {
}
