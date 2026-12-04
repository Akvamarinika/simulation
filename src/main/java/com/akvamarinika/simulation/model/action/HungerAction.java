package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class HungerAction implements Action {
    private static final int MIN_SATIETY_DECREASE = 2;
    private final Field field;

    public HungerAction(Field field) {
        this.field = field;
    }

    @Override
    public void execute() {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        for (Creature creature : creatures) {
            int stepCount = creature.getCurrentStepCount();
            if (stepCount == 0) {
                creature.decreaseSatiety(MIN_SATIETY_DECREASE);
                return;
            }
            creature.decreaseSatiety(stepCount * MIN_SATIETY_DECREASE);
        }
    }
}
