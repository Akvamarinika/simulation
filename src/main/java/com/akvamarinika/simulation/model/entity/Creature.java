package com.akvamarinika.simulation.model.entity;

import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

public abstract class Creature extends Entity {
    private static final int MAX_HEALTH = 100;
    private static final int MAX_SPEED = 5;
    private static final int MAX_SATIETY = 100;
    private static final int HUNGER_DAMAGE = 5;
    private final int speed;
    private int health;
    private int satiety;
    private int currentStepCount;

    public Creature(int speed, int health, int satiety) {
        if (speed <= 0 || speed > MAX_SPEED) {
            throw new IllegalArgumentException(
                    String.format("Speed = %d. The creature's speed must be between 1 and %d!", speed, MAX_SPEED));
        }

        if (health <= 0 || health > MAX_HEALTH) {
            throw new IllegalArgumentException(
                    String.format("Health = %d. Initial health must be between 1 and %d!", health, MAX_HEALTH));
        }

        if (satiety <= 0 || satiety > MAX_SATIETY) {
            throw new IllegalArgumentException(
                    String.format("Satiety = %d. Initial satiety must be between 1 and %d!", satiety, MAX_SATIETY));
        }

        this.speed = speed;
        this.health = health;
        this.satiety = satiety;
    }

    public void makeMove(Field field, Coordinate current, Coordinate destination) {
        field.remove(current, this);
        field.set(destination, this);
    }

    public void restoreHealth(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Health cannot be negative!");
        }

        this.health = Math.min(health + amount, MAX_HEALTH);
    }

    public void decreaseSatiety(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Satiety cannot be negative!");
        }

        this.satiety = Math.max(0, this.satiety - amount);
        if (satiety == 0) {
            takeDamage(HUNGER_DAMAGE);
        }
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage cannot be negative!");
        }

        this.health = Math.max(0, this.health - amount);
    }

    public boolean isDead() {
        return this.getHealth() == 0;
    }

    public void setCurrentStepCount(int currentStepCount) {
        if (currentStepCount < 0) {
            throw new IllegalArgumentException("Step count cannot be negative: %d ".formatted(currentStepCount));
        }

        this.currentStepCount = currentStepCount;
    }

    public void resetCurrentStepCount() {
        this.currentStepCount = 0;
    }

    public int getSpeed() {
        return speed;
    }

    public int getHealth() {
        return health;
    }

    public int getCurrentStepCount() {
        return currentStepCount;
    }

    public abstract InteractionStatus tryInteractWith(Entity entity);

    public abstract Class<? extends Entity> getTargetClass();

    public abstract boolean canWalkOn(Entity entity);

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
