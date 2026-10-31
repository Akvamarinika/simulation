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
        System.out.println(path);
        field.remove(path.getFirst(), this);
        field.set(path.get(1), this);
        System.out.println(path);
    }

    private void eatFood(Field field, Coordinate coordinate) {
        //if (!field.isCellEmpty(coordinate)){}
    }
}
