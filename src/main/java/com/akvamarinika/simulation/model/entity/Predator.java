package com.akvamarinika.simulation.model.entity;

public class Predator extends Creature {
    private static final int HERBIVORE_HP_RESTORE = 20;
    private static final int ATTACK_DAMAGE = 20;

    public Predator(int speed, int health) {
        super(speed, health);
    }

    @Override
    public boolean tryInteractWith(Entity entity) {
        if (entity instanceof Herbivore herbivore){
            if (!herbivore.isDead()){
                herbivore.takeDamage(ATTACK_DAMAGE);
                return false;
            }

            if (herbivore.isDead()){
                eat(herbivore);
                return true;
            }

        }
        return false;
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
