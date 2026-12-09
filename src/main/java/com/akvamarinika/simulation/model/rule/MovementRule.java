package com.akvamarinika.simulation.model.rule;

import com.akvamarinika.simulation.model.entity.Entity;

public interface MovementRule {
    boolean canWalkOn(Entity entity);
}
