package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Field;

@FunctionalInterface
public interface Renderer {
    void render(Field field, int moveCounter);
}
