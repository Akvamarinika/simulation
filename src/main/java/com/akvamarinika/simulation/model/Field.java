package com.akvamarinika.simulation.model;

import java.util.Map;

public class Field {
    private final int height;
    private final int width;
    private Map<Coordinate, Entity> entities;

    public Field(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}
