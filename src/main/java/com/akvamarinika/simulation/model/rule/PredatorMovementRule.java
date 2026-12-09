package com.akvamarinika.simulation.model.rule;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.creature.Herbivore;

public class PredatorMovementRule implements MovementRule {

    @Override
    public boolean canWalkOn(Entity entity) {
        if (entity instanceof Herbivore herbivore) {
            return herbivore.isDead();
        }
        return false;
    }
}
