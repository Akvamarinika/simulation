package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.rule.MovementStrategy;

public class Herbivore extends Creature {
    private static final int GRASS_HP_RESTORE = 20;

    public Herbivore(Class<? extends Entity> food, int speed, int health, int satiety, MovementStrategy movementStrategy) {
        super(food, speed, health, satiety, movementStrategy);
    }

    @Override
    protected void interactWith(Entity entity, Field field) {
        if (entity instanceof Grass grass) {
            eat(grass, field);
        }
    }

    private void eat(Grass grass, Field field) {
        field.remove(grass);
        this.restoreHealth(GRASS_HP_RESTORE);
    }
}
