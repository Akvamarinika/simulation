package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.Creature;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;
import java.util.Optional;

public class CreatureMovementAction implements Action {
    private final Field field;
    private final BFSPathFinder bfsPathFinder = new BFSPathFinder();

    public CreatureMovementAction(Field field) {
        this.field = field;
    }

    //TODO: упростить метод
    @Override
    public void execute() {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        for (Creature creature : creatures) {
            Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
            if (optionalCoordinate.isEmpty()) {
                continue;
            }
            Coordinate coordinate = optionalCoordinate.get();
            List<Coordinate> path = bfsPathFinder.findPath(field, coordinate, creature);
            if (path.isEmpty()) {
                continue;
            }
            creature.makeMove(field, path);
        }
    }
}
