package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.field.FieldUtils;
import com.akvamarinika.simulation.model.rule.MovementRule;

import java.util.*;

public class AstarPathFinder extends AbstractPathFinder implements PathFinder {
    private static final int DEFAULT_MOVEMENT_COST = 1;

    @Override
    public List<Coordinate> find(Field field, Coordinate startCoordinate, Class<? extends Entity> target, MovementRule movementRule) {
        Queue<Node> nodes = new PriorityQueue<>(Comparator.comparingInt(Node::priority));
        Map<Coordinate, Coordinate> cameFrom = new HashMap<>();
        Map<Coordinate, Integer> costs = new HashMap<>();
        List<Coordinate> targets = FieldUtils.getCoordinatesBy(target, field);

        if (targets.isEmpty()) {
            return List.of();
        }

        int startHeuristic = estimateDistanceNearestTarget(startCoordinate, targets);
        nodes.add(new Node(startCoordinate, 0, startHeuristic));
        costs.put(startCoordinate, 0);

        while (!nodes.isEmpty()) {
            Node currentNode = nodes.poll();
            Coordinate currentCoordinate = currentNode.coordinate();
            if (costs.containsKey(currentCoordinate) && costs.get(currentCoordinate) != currentNode.cost()) {
                continue;
            }

            if (targets.contains(currentCoordinate)) {
                return restorePath(cameFrom, currentCoordinate);
            }

            List<Coordinate> coordinates = getNeighbors(field, currentCoordinate, target, movementRule);
            for (Coordinate neighbor : coordinates) {
                int movementCost = getMovementCost();
                int newCost = currentNode.cost() + movementCost;
                int newHeuristic = estimateDistanceNearestTarget(neighbor, targets);
                int priority = newCost + newHeuristic;

                if (isUnvisited(neighbor, costs) || isShorterPath(neighbor, newCost, costs)) {
                    costs.put(neighbor, newCost);
                    nodes.offer(new Node(neighbor, newCost, priority));
                    cameFrom.put(neighbor, currentCoordinate);
                }
            }
        }
        return List.of();
    }

    private int getMovementCost() {
        return DEFAULT_MOVEMENT_COST;
    }

    private int estimateDistanceNearestTarget(Coordinate from, List<Coordinate> coordinates) {
        int minDistance = Integer.MAX_VALUE;

        for (Coordinate coordinate : coordinates) {
            int distance = calculateManhattanDistance(from, coordinate);
            if (distance < minDistance) {
                minDistance = distance;
            }
        }
        return minDistance;
    }

    private boolean isUnvisited(Coordinate neighbor, Map<Coordinate, Integer> costs) {
        return !costs.containsKey(neighbor);
    }

    private boolean isShorterPath(Coordinate neighbor, int newCost, Map<Coordinate, Integer> costs) {
        return costs.get(neighbor) > newCost;
    }

    private int calculateManhattanDistance(Coordinate current, Coordinate target) {
        return Math.abs(current.x() - target.x()) + Math.abs(current.y() - target.y());
    }
}
