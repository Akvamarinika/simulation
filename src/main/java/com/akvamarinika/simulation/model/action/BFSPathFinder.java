package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.Grass;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.*;

public class BFSPathFinder implements PathFinder{
    private static final List<Coordinate> SHIFT_COORDINATES = List.of(
            new Coordinate(1, 0),
            new Coordinate(-1, 0),
            new Coordinate(0, 1),
            new Coordinate(0, -1)
    );

    @Override
    public List<Coordinate> findPath(Field field, Coordinate startCoordinate){ //y=5 x=0
        Set<Coordinate> visited = new HashSet<>();
        Map<Coordinate, Coordinate> cameFrom = new HashMap<>();
        visited.add(startCoordinate);
        Queue<Coordinate> coordinates = getNeighbors(field, startCoordinate, cameFrom, visited);

        while (!coordinates.isEmpty()) {
            Coordinate current = coordinates.poll();
            Entity entity = field.getEntity(current).orElse(null);

            if (entity instanceof Grass){ //прервать поиск
                return restorePath(cameFrom, current);
            } else {
                coordinates.addAll(getNeighbors(field, current, cameFrom, visited));
            }
        }
        return new ArrayList<>();
    }

    //TODO: сократить количество параметров, очередь не пересоздавать.
    private Queue<Coordinate> getNeighbors(Field field, Coordinate current, Map<Coordinate, Coordinate> cameFrom, Set<Coordinate> visited){
        Queue<Coordinate> neighbors = new LinkedList<>();

        for (Coordinate shift : SHIFT_COORDINATES) {
            Coordinate neighbor = new Coordinate(current.x() + shift.x(), current.y() + shift.y());
            if (field.isWithinBounds(neighbor) && !visited.contains(neighbor) && isWalkable(field, neighbor)){ // добавить проверку на занятые клетки
                neighbors.add(neighbor);
                cameFrom.put(neighbor, current);
                visited.add(neighbor);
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

    private boolean isWalkable(Field field, Coordinate coordinate){
        if (field.isCellEmpty(coordinate)) {
            return true;
        }

        Entity entity = field.getEntity(coordinate).orElse(null);
        return entity instanceof Grass;
    }
}

