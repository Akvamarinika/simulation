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

    @Override
    public void execute() {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);

        for (Creature creature : creatures) {
            Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
            optionalCoordinate
                    .map(coordinate -> bfsPathFinder.findPath(field, coordinate, creature))
                    .filter(path -> !path.isEmpty())
                    .ifPresent(path -> creature.makeMove(field, path));
        }
    }
}
