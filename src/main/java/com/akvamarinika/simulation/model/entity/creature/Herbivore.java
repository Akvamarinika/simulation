package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.environment.Grass;
import com.akvamarinika.simulation.model.entity.InteractionStatus;

public class Herbivore extends Creature {
    private static final int GRASS_HP_RESTORE = 20;

    public Herbivore(int speed, int health, int satiety) {
        super(speed, health, satiety);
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
