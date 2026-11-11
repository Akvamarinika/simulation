package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;

import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private final List<Action> turnActions = new ArrayList<>();
    private final Field field;
    private final Renderer renderer;

    public Simulation(Field field, Renderer renderer) {
        this.field = field;
        this.renderer = renderer;
    }

    public void start() {
        populateField();
        configureTurnActions();
        try {
            while (true) {
                nextTurn();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void populateField() {
        EntityFactory entityFactory = new EntityFactory();
        List<Action> initActions = List.of(
                new SpawnAction(field, entityFactory, new SpawnTask(Herbivore.class, 1)),
                new SpawnAction(field, entityFactory, new SpawnTask(Grass.class, 5)),
                new SpawnAction(field, entityFactory, new SpawnTask(Rock.class, 8)),
                new SpawnAction(field, entityFactory, new SpawnTask(Tree.class, 8)),
                new SpawnAction(field, entityFactory, new SpawnTask(Predator.class, 1))
        );

        for (Action action : initActions) {
            action.execute();
        }
    }

    private void configureTurnActions() {
        turnActions.clear();
        turnActions.add(new CreatureMovementAction(field));
        turnActions.add(new RemoveDeadCreaturesAction(field));
    }

    private void nextTurn() {
        renderer.displayField(field);
        for (Action action : turnActions) {
            action.execute();
        }
    }
}
