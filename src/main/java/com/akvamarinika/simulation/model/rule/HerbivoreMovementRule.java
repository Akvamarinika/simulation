package com.akvamarinika.simulation.model.rule;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.environment.Grass;

public class HerbivoreMovementRule implements MovementRule {
    @Override
    public boolean canWalkOn(Entity entity) {
        return entity instanceof Grass;
    }
}
