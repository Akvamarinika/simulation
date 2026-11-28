package com.akvamarinika.simulation.controller;

import java.util.Optional;

public enum Command {
    PAUSE("p") {
        @Override
        void execute(SimulationController simulation) {
            simulation.togglePause();
        }
    },
    QUIT("q") {
        @Override
        void execute(SimulationController simulation) {
            simulation.stop();
        }
    },
    NEXT("n") {
        @Override
        void execute(SimulationController simulation) {
            simulation.requestStep();
        }
    };

    private final String symbol;

    Command(String symbol) {
        this.symbol = symbol;
    }

    abstract void execute(SimulationController simulation);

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
