package com.akvamarinika.simulation.view.input;

import com.akvamarinika.simulation.view.Message;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleCommandInput implements CommandInput {
    private final Scanner scanner = new Scanner(System.in);
    private final Message message;
    private final Map<String, Command> commands;

    public ConsoleCommandInput(Message message, Map<Command, String> commandKeys) {
        this.message = message;
        this.commands = createCommandMap(commandKeys);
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

    private Map<String, Command> createCommandMap(Map<Command, String> commandKeys) {
        Map<String, Command> commands = new HashMap<>();
        commandKeys.forEach( (command, string) ->
                commands.put(string.toLowerCase(), command));
        return commands;
    }

    private String normalize(String text) {
        return text.trim().toLowerCase();
    }
}
