package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;
import java.util.Optional;

public class RemoveDeadCreaturesAction implements Action {
    private final Field field;

    public RemoveDeadCreaturesAction(Field field) {
        this.field = field;
    }

    @Override
    public void execute() {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        for (Creature creature : creatures) {
            if (creature.isDead()) {
                Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
                optionalCoordinate
                        .ifPresent(coordinate -> field.remove(coordinate, creature));
            }
        }
    }
}
