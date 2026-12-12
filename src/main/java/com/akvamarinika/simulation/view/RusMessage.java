package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Coordinate;
import com.akvamarinika.simulation.view.input.Command;

import java.util.Map;

public class RusMessage implements Message {
    private static final String WELCOME_HEADER = "Симуляция запущена! Сейчас на паузе.";
    private static final String UNKNOWN_COMMAND_HEADER = "Неизвестная команда.";
    private static final String MOVE_COUNTER_TEMPLATE = "Текущий ход: %d";
    private static final String CREATURES_HEADER = "--- Состояние существ --- ";
    private static final String CREATURE_INFO_TEMPLATE = "%s %s %s HP: %d, Сытость: %d";
    private final Map<Command, String> commandKeys;

    public RusMessage(Map<Command, String> commandKeys) {
        this.commandKeys = commandKeys;
    }

    @Override
    public String welcomeMessage() {
        return String.format("%s%n%s", WELCOME_HEADER, availableCommands());
    }

    @Override
    public String unknownCommand() {
        return String.format("%s%n%s", UNKNOWN_COMMAND_HEADER, availableCommands());
    }

    @Override
    public String moveCounter(int counter) {
        return String.format(MOVE_COUNTER_TEMPLATE, counter);
    }

    @Override
    public String creaturesStatusHeader() {
        return CREATURES_HEADER;
    }

    @Override
    public String creatureInfo(String sprite, String name, Coordinate coordinate, int health, int satiety) {
        return String.format(CREATURE_INFO_TEMPLATE, sprite, name, coordinate, health, satiety);
    }

    private String availableCommands() {
        return """
                Доступные команды:
                  [%s] — пауза / продолжить
                  [%s] — шаг (на паузе)
                  [%s] — показать / скрыть инфо о существах
                  [%s] — выход
                """.formatted(
                commandKeys.get(Command.PAUSE),
                commandKeys.get(Command.NEXT),
                commandKeys.get(Command.INFO),
                commandKeys.get(Command.QUIT)
        );
    }
}
