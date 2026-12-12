package com.akvamarinika.simulation.view.input;

import java.util.Optional;

@FunctionalInterface
public interface CommandInput {
    Optional<Command> readCommand();
}
