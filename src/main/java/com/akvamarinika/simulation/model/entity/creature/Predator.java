package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.rule.MovementStrategy;

public class Predator extends Creature {
    private static final int HERBIVORE_HP_RESTORE = 20;
    private static final int ATTACK_DAMAGE = 20;

    public Predator(Class<? extends Entity> food, int speed, int health, int satiety, MovementStrategy movementStrategy) {
        super(food, speed, health, satiety, movementStrategy);
    }

    @Override
    protected void interactWith(Entity entity, Field field) {
        if (entity instanceof Herbivore herbivore) {
            if (!herbivore.isDead()) {
                herbivore.takeDamage(ATTACK_DAMAGE);
            }

            if (herbivore.isDead()) {
                eat(herbivore, field);
            }
        }
    }

    private void eat(Herbivore herbivore, Field field) {
        field.remove(herbivore);
        this.restoreHealth(HERBIVORE_HP_RESTORE);
    }
}
