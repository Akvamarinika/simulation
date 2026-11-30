package com.akvamarinika.simulation.model.entity;

public class Herbivore extends Creature {
    private static final int GRASS_HP_RESTORE = 20;

    public Herbivore(int speed, int health, int satiety) {
        super(speed, health, satiety);
    }

    @Override
    public InteractionStatus tryInteractWith(Entity entity) {
        if (entity instanceof Grass grass) {
            eat(grass);
            return InteractionStatus.CAN_MOVE;
        }

        return InteractionStatus.NONE;
    }

    @Override
    public Class<? extends Entity> getTargetClass() {
        return Grass.class;
    }

    @Override
    public boolean canWalkOn(Entity entity) {
        return entity instanceof Grass;
    }

    private void eat(Grass grass) {
        this.restoreHealth(GRASS_HP_RESTORE);
    }
}
