package com.akvamarinika.simulation.model.entity.creature;

import com.akvamarinika.simulation.model.entity.Entity;
import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.model.pathfinding.PathFinder;
import com.akvamarinika.simulation.model.rule.MovementRule;
import com.akvamarinika.simulation.model.rule.MovementStrategy;

import java.util.List;
import java.util.Optional;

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
    private final MovementStrategy movementStrategy;

    public Creature(Class<? extends Entity> food, int speed, int health, int satiety, MovementStrategy movementStrategy) {
        this.food = food;
        this.speed = requireInRange(speed, 1, MAX_SPEED, "Speed");
        this.health = requireInRange(health, 1, MAX_HEALTH, "Health");
        this.satiety = requireInRange(satiety, 1, MAX_SATIETY, "Satiety");
        this.movementStrategy = movementStrategy;
    }

    public void makeMove(Field field) {
        PathFinder pathFinder = movementStrategy.pathFinder();
        MovementRule movementRule = movementStrategy.movementRule();
        Optional<Coordinate> optionalCoordinate = field.getCoordinate(this);
        optionalCoordinate
                .map(coordinate -> pathFinder.find(field, coordinate, food, movementRule))
                .filter(path -> !path.isEmpty())
                .ifPresent(coordinates -> performStep(coordinates, field));
    }

    public void applyHunger() {
        int satietyDecrease = (currentStepCount == 0) ? MIN_SATIETY_DECREASE : currentStepCount * MIN_SATIETY_DECREASE;
        this.decreaseSatiety(satietyDecrease);
        currentStepCount = 0;
    }

    public boolean isDead() {
        return this.getHealth() == 0;
    }

    public int getHealth() {
        return health;
    }

    public int getSatiety() {
        return satiety;
    }

    protected abstract void interactWith(Entity entity, Field field);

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

    // индекс координаты в path совпадает с количеством шагов от начальной координаты
    private void performStep(List<Coordinate> path, Field field) {
        int stepsToMove = Math.min(speed, path.size() - 1);
        Coordinate destination = path.get(stepsToMove);

        interact(destination, field);

        if (field.isCellEmpty(destination)){
            field.remove(this);
            field.set(destination, this);
            this.setCurrentStepCount(stepsToMove);
        }
    }

    private void interact(Coordinate destination, Field field) {
        field.getEntity(destination)
                .ifPresent(entity -> interactWith(entity, field));
    }

    private void decreaseSatiety(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Satiety cannot be negative!");
        }

        this.satiety = Math.max(0, this.satiety - amount);
        if (satiety == 0) {
            takeDamage(HUNGER_DAMAGE);
        }
    }

    private void setCurrentStepCount(int currentStepCount) {
        if (currentStepCount < 0) {
            throw new IllegalArgumentException("Step count cannot be negative: %d ".formatted(currentStepCount));
        }

        this.currentStepCount = currentStepCount;
    }

    private static int requireInRange(int value, int minValue, int maxValue, String fieldName) {
        if (value < minValue || value > maxValue) {
            throw new IllegalArgumentException(
                    String.format("%s = %d. Must be between %d and %d!", fieldName, value, minValue, maxValue));
        }
        return value;
    }
}
