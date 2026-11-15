package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Field;

public interface Renderer {
    void displayField(Field field);
    void displayMoveCounter(int moveCounter);
}
