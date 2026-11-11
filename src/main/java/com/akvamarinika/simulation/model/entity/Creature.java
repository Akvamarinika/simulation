package com.akvamarinika.simulation.model.entity;

import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

public abstract class Creature extends Entity {
    private static final int MAX_HEALTH = 100;
    private int speed;
    private int health;

    public Creature(int speed, int health) {
        setSpeed(speed); // TODO Проверить корректность
        setHealth(health);
    }

    public void makeMove(Field field, Coordinate current, Coordinate destination) {
        //int index = Math.min(speed, path.size() - 1);
        //Coordinate destination = path.get(index);
        field.remove(current, this);
        field.set(destination, this);
    }

    public void takeDamage(int damage) {
        int health = Math.max(0, this.health - damage);
        setHealth(health);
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

    public void restoreHealth(int amount) {
        setHealth(getHealth() + amount);
    }
     public boolean isDead(){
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
        } else this.health = Math.max(health, 0);
    }
}
