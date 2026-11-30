package com.akvamarinika.simulation.view;

import com.akvamarinika.simulation.model.field.Coordinate;

public class RusMessage implements Message {
    private static final String AVAILABLE_COMMANDS = """
            Доступные команды:
              [p] — пауза / продолжить
              [n] — шаг (на паузе)
              [i] — показать / скрыть инфо о существах
              [q] — выход
            """;
    private static final String WELCOME_HEADER = "Симуляция запущена! Сейчас на паузе.";
    private static final String UNKNOWN_COMMAND_HEADER = "Неизвестная команда.";
    private static final String MOVE_COUNTER_TEMPLATE = "Текущий ход: %d%n";
    private static final String CREATURES_HEADER = "--- Состояние существ --- \n";
    private static final String CREATURE_INFO_TEMPLATE = "%s %s %s HP: %d, Сытость: %d";

    @Override
    public String welcomeMessage() {
        return String.format("%s%n%s", WELCOME_HEADER, AVAILABLE_COMMANDS);
    }

    @Override
    public String unknownCommand() {
        return String.format("%s%n%s", UNKNOWN_COMMAND_HEADER, AVAILABLE_COMMANDS);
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
}
