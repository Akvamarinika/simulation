package com.akvamarinika.simulation.view.render;

import com.akvamarinika.simulation.model.field.Field;

public interface Renderer {
    void renderField(Field field);
    void renderMoveCounter(int moveCounter);
    void renderWelcomeMessage();
    void renderUnknownCommand();
    void renderCreaturesInfo(boolean isShowCreaturesInfo, Field field);
}
