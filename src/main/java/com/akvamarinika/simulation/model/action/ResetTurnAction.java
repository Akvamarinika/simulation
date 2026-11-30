package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class ResetTurnAction implements Action {
    private final Field field;

    public ResetTurnAction(Field field) {
        this.field = field;
    }

    @Override
    public void execute() {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        for (Creature creature : creatures) {
            creature.resetCurrentStepCount();
        }
    }
}
