package com.akvamarinika.simulation.controller;

import java.util.Optional;
import java.util.function.Consumer;

public enum Command {
    PAUSE("p", SimulationController::togglePause),
    QUIT("q", SimulationController::stop),
    NEXT("n", SimulationController::requestStep),
    INFO("i", SimulationController::toggleCreaturesInfo);

    private final String symbol;
    private final Consumer<SimulationController> action;

    Command(String symbol, Consumer<SimulationController> action) {
        this.symbol = symbol;
        this.action = action;
    }

    public void execute(SimulationController controller) {
        action.accept(controller);
    }

    public static Optional<Command> fromSymbol(String input) {
        if (input == null) {
            return Optional.empty();
        }

        for (Command value : values()) {
            if (value.symbol.equalsIgnoreCase(input.trim())) {
                return Optional.of(value);
            }
        }
        return Optional.empty();
    }
}
