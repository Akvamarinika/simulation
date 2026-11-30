package com.akvamarinika.simulation.model.dto;

import com.akvamarinika.simulation.model.field.Field;

public record SimulationStateDto (Field field, int turnCounter
) { }
