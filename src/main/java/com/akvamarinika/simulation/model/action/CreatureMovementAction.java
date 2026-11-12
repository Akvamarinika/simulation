package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.Creature;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.InteractionStatus;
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
            if (optionalCoordinate.isEmpty() || creature.isDead()) {
                continue;
            }

            optionalCoordinate
                    .map(coordinate -> bfsPathFinder.findPath(field, coordinate, creature))
                    .filter(path -> !path.isEmpty())
                    .ifPresent(path -> this.performStep(path, creature));
        }
    }

    private void performStep(List<Coordinate> path, Creature creature) {
        Coordinate current = path.getFirst();
        Coordinate destination = this.getNextStep(path, creature);
        InteractionStatus status = interact(destination, creature);

        if (status == InteractionStatus.NONE || status == InteractionStatus.CAN_MOVE) {
            creature.makeMove(field, current, destination);
        }
    }

    private Coordinate getNextStep(List<Coordinate> path, Creature creature) {
        int speed = creature.getSpeed();
        int index = Math.min(speed, path.size() - 1);
        return path.get(index);
    }

    private InteractionStatus interact(Coordinate destination, Creature creature) {
        Optional<Entity> entityOptional = field.getEntity(destination);
        return entityOptional
                .map(creature::tryInteractWith)
                .orElse(InteractionStatus.NONE);
    }
}
