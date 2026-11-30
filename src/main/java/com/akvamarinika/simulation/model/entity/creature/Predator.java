package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.InteractionStatus;

public class Predator extends Creature {
    private static final int HERBIVORE_HP_RESTORE = 20;
    private static final int ATTACK_DAMAGE = 20;

    public Predator(int speed, int health, int satiety) {
        super(speed, health, satiety);
    }

    @Override
    public InteractionStatus tryInteractWith(Entity entity) {
        if (entity instanceof Herbivore herbivore) {
            if (!herbivore.isDead()) {
                herbivore.takeDamage(ATTACK_DAMAGE);
            }

            if (herbivore.isDead()) {
                eat(herbivore);
                return InteractionStatus.CAN_MOVE;
            } else {
                return InteractionStatus.CANNOT_MOVE;
            }
        }
        return InteractionStatus.NONE;
    }

    @Override
    public Class<? extends Entity> getTargetClass() {
        return Herbivore.class;
    }

    @Override
    public boolean canWalkOn(Entity entity) {
        if (entity instanceof Herbivore herbivore) {
            return herbivore.isDead();
        }
        return false;
    }

    private void eat(Herbivore herbivore) {
        this.restoreHealth(HERBIVORE_HP_RESTORE);
    }
}
