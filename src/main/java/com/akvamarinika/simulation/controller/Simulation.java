package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.EntityFactory;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.entity.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;

import java.util.ArrayList;
import java.util.List;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class Simulation {
    private final List<Action> turnActions = new ArrayList<>();
    private final Field field;
    private final Renderer renderer;
    private final InputConsole input;
    private final Object monitor = new Object();
    private SimulationStatus status = SimulationStatus.RUNNING;
    private final EntitySpawn entitySpawn;

    public Simulation(Field field, Renderer renderer, InputConsole input) {
        this.field = field;
        this.renderer = renderer;
        this.input = input;
        //TODO: подумать, что можно сделать с созданием этих объектов:
        EntityFactory entityFactory = new EntityFactory();
        entitySpawn = new EntitySpawn(field, entityFactory);
    }

    public void start() {
        populateField();
        configureTurnActions();

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                SimulationStatus simulationStatus;

                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        synchronized (monitor){
                            while (status == PAUSED){
                                monitor.wait();
                            }
                            simulationStatus = status;
                        }

                        switch (simulationStatus ) {
                            case STEP_REQUESTED -> nextTurn();
                            case RUNNING -> {nextTurn(); Thread.sleep(1000);}
                            case STOPPED -> Thread.currentThread().interrupt();
                        }

                        synchronized (monitor){
                            if (status == STEP_REQUESTED){
                                status = SimulationStatus.PAUSED;
                            }
                        }

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });

        thread.start();

        while (true) {
            String symbol = input.readSymbol();
            synchronized (monitor) {
                if (symbol.equals("p")) {
                    status = SimulationStatus.PAUSED;
                }

                if (status == SimulationStatus.PAUSED && symbol.equals("n")) {
                    status = STEP_REQUESTED;
                    monitor.notify();
                }

                if (symbol.equals("s")) {
                    status = SimulationStatus.RUNNING;
                    monitor.notify();
                }

                if (symbol.equals("q")) {
                    status = STOPPED;
                    monitor.notify();
                    break;
                }
            }
        }
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void populateField() {
        List<Action> initActions = List.of(
                new SpawnAction(field, entityFactory, new SpawnTask(Herbivore.class, 1)),
                new SpawnAction(field, entityFactory, new SpawnTask(Grass.class, 5)),
                new SpawnAction(field, entityFactory, new SpawnTask(Rock.class, 8)),
                new SpawnAction(field, entityFactory, new SpawnTask(Tree.class, 8)),
                new SpawnAction(field, entityFactory, new SpawnTask(Predator.class, 1))
                new SpawnAction(entitySpawn, new SpawnTask(Herbivore.class, 1)),
                new SpawnAction(entitySpawn, new SpawnTask(Grass.class, 5)),
                new SpawnAction(entitySpawn, new SpawnTask(Rock.class, 8)),
                new SpawnAction(entitySpawn, new SpawnTask(Tree.class, 8)),
                new SpawnAction(entitySpawn, new SpawnTask(Predator.class, 1))
        );

        for (Action action : initActions) {
            action.execute();
        }
    }

    private void configureTurnActions() {
        turnActions.clear();
        turnActions.add(new CreatureMovementAction(field));
        turnActions.add(new RemoveDeadCreaturesAction(field));
        turnActions.add(new RespawnGrassAction(field, entitySpawn));
    }

    public void nextTurn() {
        renderer.displayField(field);
        for (Action action : turnActions) {
            action.execute();
        }
    }
}
