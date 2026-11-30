package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.controller.Command;

import java.util.Optional;
import java.util.Scanner;

public class InputConsole implements UserInput {
    private final Scanner scanner = new Scanner(System.in);

    public Optional<Command> readCommand() {
        String input = scanner.nextLine().trim();
        return Command.fromSymbol(input);
    }
}
