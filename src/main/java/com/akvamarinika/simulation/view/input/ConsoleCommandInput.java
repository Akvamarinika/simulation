package com.akvamarinika.simulation.view.input;

import com.akvamarinika.simulation.view.Message;

import java.util.Map;
import java.util.Scanner;

public class ConsoleCommandInput implements CommandInput {
    private final Scanner scanner = new Scanner(System.in);
    private final Message message;
    private final Map<String, Command> commands;

    public ConsoleCommandInput(Message message, Map<String, Command> commands) {
        this.message = message;
        this.commands = commands;
    }

    public Command read() {
        while (true) {
            String input = scanner.nextLine();
            String normalizeInput = normalize(input);

            if (commands.containsKey(normalizeInput)) {
                return commands.get(normalizeInput);
            }

            System.out.printf(message.unknownCommand());
        }
    }

    private String normalize(String text) {
        return text.trim().toLowerCase();
    }
}
