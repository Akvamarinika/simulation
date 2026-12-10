package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.creature.Creature;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class RemoveDeadCreaturesAction implements Action {

    @Override
    public void execute(Field field) {
        List<Creature> creatures = field.getEntitiesBy(Creature.class);
        for (Creature creature : creatures) {
            if (creature.isDead()) {
                 field.remove(creature);
            }
        }
    }
}
