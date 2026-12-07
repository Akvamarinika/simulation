package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.entity.InteractionStatus;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

public abstract class Creature extends Entity {
    private static final int MAX_HEALTH = 100;
    private static final int MAX_SPEED = 5;
    private static final int MAX_SATIETY = 100;
    private static final int MIN_SATIETY_DECREASE = 2;
    private static final int HUNGER_DAMAGE = 5;
    private final Class<? extends Entity> food;
    private final int speed;
    private int health;
    private int satiety;
    private int currentStepCount;

    public Creature(int speed, int health, int satiety) {
        this.speed = requireInRange(speed, 1, MAX_SPEED, "Speed");
        this.health = requireInRange(health, 1, MAX_HEALTH, "Health");
        this.satiety = requireInRange(satiety, 1, MAX_SATIETY, "Satiety");
    }

    public void makeMove(Field field, Coordinate current, Coordinate destination) {
        field.remove(current, this);
        field.set(destination, this);
    }
    public void applyHunger() {
        int satietyDecrease = (currentStepCount == 0) ? MIN_SATIETY_DECREASE : currentStepCount * MIN_SATIETY_DECREASE;
        this.decreaseSatiety(satietyDecrease);
        currentStepCount = 0;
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

    public boolean isDead() {
        return this.getHealth() == 0;
    }

    private void setCurrentStepCount(int currentStepCount) {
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

    public int getSatiety() {
        return satiety;
    }

    public int getCurrentStepCount() {
        return currentStepCount;
    }

    public abstract InteractionStatus interactWith(Entity entity);

    public abstract Class<? extends Entity> getTargetClass();

    public abstract boolean canWalkOn(Entity entity);

    protected void restoreHealth(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Health cannot be negative!");
        }

        this.health = Math.min(health + amount, MAX_HEALTH);
    }

    protected void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Damage cannot be negative!");
        }

        this.health = Math.max(0, this.health - amount);
    }

    private static int requireInRange(int value, int minValue, int maxValue, String fieldName) {
        if (value < minValue || value > maxValue) {
            throw new IllegalArgumentException(
                    String.format("%s = %d. Must be between %d and %d!", fieldName, value, minValue, maxValue));
        }
        return value;
    }
}
