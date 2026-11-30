package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.SimulationContext;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;

import java.util.List;
import java.util.Objects;

public class Simulation {
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private final Field field;
    private final Renderer renderer;
    private int turnCounter = 0;

    public Simulation(SimulationContext context) {
        Objects.requireNonNull(context, "SimulationContext must not be null");
        this.initActions = context.initActions();
        this.turnActions = context.turnActions();
        this.field = context.field();
        this.renderer = context.renderer();
    }

    public void init() {
        execute(initActions);
        renderer.render(field, turnCounter);
    }

    public void nextTurn() {
        execute(turnActions);
        turnCounter++;
        renderer.render(field, turnCounter);
    }

    private void execute(List<Action> actions) {
        for (Action action : actions) {
            action.execute();
        }
    }
}
