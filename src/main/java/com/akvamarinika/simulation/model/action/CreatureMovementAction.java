package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.InteractionStatus;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.pathfinding.AstarPathFinder;
import com.akvamarinika.simulation.model.pathfinding.PathFinder;

import java.util.List;
import java.util.Optional;

public class CreatureMovementAction implements Action {
    private final Field field;
    private final PathFinder pathFinder = new AstarPathFinder();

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
                    .map(coordinate -> pathFinder.findPath(field, coordinate, creature))
                    .filter(path -> !path.isEmpty())
                    .ifPresent(path -> this.performStep(path, creature));
        }
    }

    // индекс координаты в path совпадает с количеством шагов от начальной координаты
    private void performStep(List<Coordinate> path, Creature creature) {
        Coordinate current = path.getFirst();
        int speed = creature.getSpeed();
        int stepsToMove = Math.min(speed, path.size() - 1);
        Coordinate destination = path.get(stepsToMove);
        InteractionStatus status = interact(destination, creature);

        if (status == InteractionStatus.NONE || status == InteractionStatus.CAN_MOVE) {
            creature.makeMove(field, current, destination);
            creature.setCurrentStepCount(stepsToMove);
        }
    }

    private InteractionStatus interact(Coordinate destination, Creature creature) {
        Optional<Entity> entityOptional = field.getEntity(destination);
        return entityOptional
                .map(creature::tryInteractWith)
                .orElse(InteractionStatus.NONE);
    }
}
