package com.akvamarinika.simulation.model.field;

public final class FieldUtils {
    private FieldUtils() {}

    public static int calculateArea(Field field) {
        return field.getWidth() * field.getHeight();
    }
}
