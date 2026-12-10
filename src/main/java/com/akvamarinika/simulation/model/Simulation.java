package com.akvamarinika.simulation.model;

import com.akvamarinika.simulation.model.factory.SimulationContext;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.dto.SimulationStateDto;
import com.akvamarinika.simulation.model.field.Field;

import java.util.List;
import java.util.Objects;

public class Simulation {
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private final Field field;
    private int turnCounter = 0;

    public Simulation(SimulationContext context) {
        Objects.requireNonNull(context, "SimulationContext must not be null");
        this.initActions = context.initActions();
        this.turnActions = context.turnActions();
        this.field = context.field();
    }

    public SimulationStateDto getSimulationStateDto() {
        return new SimulationStateDto(field, turnCounter);
    }

    public void init() {
        execute(initActions);
    }

    public void nextTurn() {
        execute(turnActions);
        turnCounter++;
    }

    private void execute(List<Action> actions) {
        for (Action action : actions) {
            action.execute(field);
        }
    }
}
