package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.controller.Command;

import java.util.Optional;
import java.util.Scanner;

public class InputConsole implements UserInput {
    private final Scanner scanner = new Scanner(System.in);

    public Command readCommand() {
        while (true) {
            String input = scanner.nextLine().trim();
            Optional<Command> optionalCommand = Command.fromSymbol(input);
            if (optionalCommand.isPresent()) {
                return optionalCommand.get();
            }

            System.err.println("""
                    Неизвестная команда. Доступные:
                      [s] — старт
                      [p] — пауза / продолжить
                      [n] — шаг (на паузе)
                      [q] — выход
                    """);
        }
    }
}
