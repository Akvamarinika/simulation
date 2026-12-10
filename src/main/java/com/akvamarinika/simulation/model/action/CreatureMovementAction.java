package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;
import java.util.Optional;

public class CreatureMovementAction implements Action {

    @Override
    public void execute(Field field) {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);

        for (Creature creature : creatures) {
            Optional<Coordinate> optionalCoordinate = field.getCoordinate(creature);
            if (optionalCoordinate.isEmpty() || creature.isDead()) {
                continue;
            }

            creature.makeMove(field);
        }
    }
}
