package com.akvamarinika.simulation.view.input;

import java.util.Optional;
import java.util.Scanner;

public class ConsoleCommandInput implements CommandInput {
    private final Scanner scanner = new Scanner(System.in);

    public Optional<Command> readCommand() {
        String input = scanner.nextLine().trim();
        return Command.fromSymbol(input);
    }
}
