package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.entity.Entity;

public record SpawnTask(
        Class<? extends Entity> entityClass,
        int count
) {
}
