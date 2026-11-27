package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.controller.Command;

@FunctionalInterface
public interface UserInput {
    Command readCommand();
}
