package com.akvamarinika.simulation.model.entity;

import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

public abstract class Creature extends Entity {
    private static final int MAX_HEALTH = 100;
    private static final int MAX_SATIETY = 100;
    private static final int STARVATION_DAMAGE = 5;
    private int speed;
    private int health;
    private int satiety;
    private int currentStepCount;

    public Creature(int speed, int health) {
        setSpeed(speed); // TODO Проверить корректность
        setHealth(health);
    }

    public void makeMove(Field field, Coordinate current, Coordinate destination) {
        field.remove(current, this);
        field.set(destination, this);
    }

    public void takeDamage(int damage) {
        int health = Math.max(0, this.health - damage);
        setHealth(health);
    }

    public void decreaseSatiety(int amount) {
        int satiety = Math.max(0, this.satiety - amount);
        setSatiety(satiety);

        if (satiety == 0) {
            takeDamage(STARVATION_DAMAGE);
        }
    }

    public void setCurrentStepCount(int currentStepCount){
        if (currentStepCount < 0){
            throw new IllegalArgumentException("Step count cannot be negative: %d ".formatted(currentStepCount));
        }
        this.currentStepCount = currentStepCount;
    }

    public void resetCurrentStepCount(){
        this.currentStepCount = 0;
    }

    public abstract InteractionStatus tryInteractWith(Entity entity);

    public abstract Class<? extends Entity> getTargetClass();

    public abstract boolean canWalkOn(Entity entity);

    public int getSpeed() {
        return speed;
    }

    public int getHealth() {
        return health;
    }

    public int getCurrentStepCount() {
        return currentStepCount;
    }

    public void restoreHealth(int amount) {
        setHealth(getHealth() + amount);
    }

    public boolean isDead() {
        return this.getHealth() == 0;
    }

    private void setSpeed(int speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed = %d. The creature's speed must be greater than zero!".formatted(speed));
        }

        this.speed = speed;
    }

    private void setHealth(int health) {
        if (health > MAX_HEALTH) {
            this.health = MAX_HEALTH;
        } else {
            this.health = Math.max(health, 0);
        }
    }

    private void setSatiety(int satiety){
        if (satiety > MAX_SATIETY){
            this.satiety = MAX_SATIETY;
        } else {
            this.satiety = Math.max(0, satiety);
        }
    }
}
