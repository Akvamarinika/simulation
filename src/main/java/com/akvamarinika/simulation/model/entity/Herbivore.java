package com.akvamarinika.simulation.model.entity;

import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;

public class Herbivore extends Creature{

    public Herbivore(int speed, int health){
        super(speed, health);
    }

    @Override
    public void makeMove(Field field, List<Coordinate> path) {
        int speed = this.getSpeed();
        if (path.isEmpty() || speed <= 0){ // TODO Вынести speed <= 0 (проверять при создании объекта)
            return;
        }

        int index = Math.min(speed, path.size()-1);
        field.set(path.get(index), this);
        field.remove(path.getFirst(), this);
    }

    @Override
    public Class<? extends Entity> getTargetClass() {
        return Grass.class;
    }

    @Override
    public boolean canWalkOn(Entity entity) {
        return entity instanceof Grass;
    }

    private void eatFood(Field field, Coordinate coordinate) {
        //if (!field.isCellEmpty(coordinate)){}
    }

}
