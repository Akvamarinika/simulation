package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.model.Field;
import com.akvamarinika.simulation.view.Renderer;

public class Simulation {
    private final Field field;
    private final Renderer renderer;

    public Simulation(Field field, Renderer renderer) {
        this.field = field;
        this.renderer = renderer;
    }

    public void start() {
        renderer.displayField(field.getHeight(), field.getWidth());
    }
}
