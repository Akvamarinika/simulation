package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.controller.Command;

import java.util.Optional;

@FunctionalInterface
public interface UserInput {
    Optional<Command> readCommand();
}
