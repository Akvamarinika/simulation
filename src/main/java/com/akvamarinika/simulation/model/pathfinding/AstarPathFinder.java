package com.akvamarinika.simulation.model.pathfinding;

import com.akvamarinika.simulation.model.entity.Creature;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.*;

public class AstarPathFinder implements PathFinder {
    private static final List<Coordinate> SHIFT_COORDINATES = List.of(
            new Coordinate(1, 0),
            new Coordinate(-1, 0),
            new Coordinate(0, 1),
            new Coordinate(0, -1)
    );

    @Override
    public List<Coordinate> findPath(Field field, Coordinate startCoordinate, Creature creature) {
        Class<? extends Entity> target = creature.getTargetClass();
        Queue<Node> nodes = new PriorityQueue<>(Comparator.comparingInt(Node::priority));
        Map<Coordinate, Coordinate> cameFrom = new HashMap<>();
        Map<Coordinate, Integer> costSoFar = new HashMap<>();
        List<Coordinate> targets = field.getCoordinatesBy(target);

        if (targets.isEmpty()) {
            return List.of();
        }

        int startHeuristic = estimateDistanceNearestTarget(startCoordinate, targets);
        nodes.add(new Node(startCoordinate, 0, startHeuristic));
        costSoFar.put(startCoordinate, 0);

        while (!nodes.isEmpty()) {
            Node currentNode = nodes.poll();
            Coordinate currentCoordinate = currentNode.coordinate();
            if (costSoFar.containsKey(currentCoordinate) && costSoFar.get(currentCoordinate) != currentNode.cost()) {
                continue;
            }

            if (targets.contains(currentCoordinate)) {
                return restorePath(cameFrom, currentCoordinate);
            }

            List<Coordinate> coordinates = getNeighbors(field, currentCoordinate, creature);
            for (Coordinate neighbor : coordinates) {
                int movementCost = getMovementCost(currentNode, neighbor);
                int newCost = currentNode.cost() + movementCost;
                int newHeuristic = estimateDistanceNearestTarget(neighbor, targets);
                int priority = newCost + newHeuristic;

                // первый найденный путь до соседа
                if (!costSoFar.containsKey(neighbor)) {
                    costSoFar.put(neighbor, newCost);
                    nodes.offer(new Node(neighbor, newCost, priority));
                    cameFrom.put(neighbor, currentCoordinate);
                    continue;
                }

                // найден более короткий путь
                if (costSoFar.get(neighbor) > newCost) {
                    costSoFar.put(neighbor, newCost);
                    nodes.offer(new Node(neighbor, newCost, priority));
                    cameFrom.put(neighbor, currentCoordinate);
                }
            }
        }
        return List.of();
    }

    private int getMovementCost(Node from, Coordinate to) {
        return 1;
    }

    private int estimateDistanceNearestTarget(Coordinate from, List<Coordinate> coordinates){
        int minDistance = Integer.MAX_VALUE;

        for (Coordinate coordinate : coordinates){
            int distance = calculateManhattanDistance(from, coordinate);
            if (distance < minDistance) {
                minDistance = distance;
            }
        }
        return minDistance;
    }

    private List<Coordinate> restorePath(Map<Coordinate, Coordinate> cameFrom, Coordinate target) {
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

    private List<Coordinate> getNeighbors(Field field, Coordinate current, Creature creature) {
        List<Coordinate> nodes = new ArrayList<>();

        for (Coordinate shift : SHIFT_COORDINATES) {
            Coordinate neighbor = new Coordinate(current.x() + shift.x(), current.y() + shift.y());

            if (field.isWithinBounds(neighbor) && (isTarget(field, neighbor, creature) || isWalkable(field, neighbor, creature))) {
                nodes.add(neighbor);
            }
        }
        return nodes;
    }

    private boolean isTarget(Field field, Coordinate coordinate, Creature creature) {
        Class<? extends Entity> target = creature.getTargetClass();
        Optional<Entity> optionalEntity = field.getEntity(coordinate);
        return optionalEntity.filter(target::isInstance).isPresent();
    }

    private boolean isWalkable(Field field, Coordinate coordinate, Creature creature) {
        Optional<Entity> optionalEntity = field.getEntity(coordinate);
        if (optionalEntity.isEmpty()) {
            return true;
        }

        Entity entity = optionalEntity.get();
        return creature.canWalkOn(entity);
    }

    private int calculateManhattanDistance(Coordinate current, Coordinate target) {
        return Math.abs(current.x() - target.x()) + Math.abs(current.y() - target.y());
    }
}
