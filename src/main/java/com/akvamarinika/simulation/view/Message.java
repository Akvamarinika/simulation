package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Coordinate;

public interface Message {
    String welcomeMessage();
    String unknownCommand();
    String moveCounter(int counter);
    String creaturesStatusHeader();
    String creatureInfo(String sprite, String name, Coordinate coordinate, int health, int satiety);
}
