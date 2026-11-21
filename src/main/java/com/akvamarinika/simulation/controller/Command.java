package com.akvamarinika.simulation.controller;

import java.util.Optional;

public enum Command {
    PAUSE("p"),
    QUIT("q"),
    NEXT("n"),
    START("s");

    private final String symbol;

    Command(String symbol) {
        this.symbol = symbol;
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
