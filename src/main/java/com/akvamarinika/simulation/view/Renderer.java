package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Field;

public interface Renderer {
    void render(Field field, int moveCounter);
    void displayWelcomeMessage();
    void displayUnknownCommand();
    void toggleCreaturesInfo();
}
