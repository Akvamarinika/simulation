package com.akvamarinika.simulation.model.action;

import com.akvamarinika.simulation.model.field.Field;

@FunctionalInterface
public interface Action {
    void execute(Field field);
}
