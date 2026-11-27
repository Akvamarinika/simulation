package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.SimulationContext;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;
import com.akvamarinika.simulation.view.UserInput;

import java.util.List;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class Simulation {
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private final Field field;
    private final UserInput userInput;
    private final Renderer renderer;
    private int moveCounter = 0;
    private final Object monitor = new Object();
    private SimulationStatus status = SimulationStatus.RUNNING;

    public Simulation(SimulationContext context) {
        this.initActions = context.initActions();
        this.turnActions = context.turnActions();
        this.field = context.field();
        this.userInput = context.userInput();
        this.renderer = context.renderer();
    }

    public void start() {
        populateField();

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
                            case STEP_REQUESTED -> {nextTurn(); moveCounter++;}
                            case RUNNING -> {nextTurn(); moveCounter++; Thread.sleep(1000);}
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
            Command command = this.readCommand();
            synchronized (monitor) {
                if (command == Command.PAUSE) {
                    status = SimulationStatus.PAUSED;
                }

                if (status == SimulationStatus.PAUSED && command == Command.PAUSE) {
                    status = STEP_REQUESTED;
                    monitor.notify();
                }

                if (command == Command.START) {
                    status = SimulationStatus.RUNNING;
                    monitor.notify();
                }

                if (command == Command.QUIT) {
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

    private Command readCommand() {
        return userInput.readCommand();
    }

    private void populateField() {
        for (Action action : initActions) {
            action.execute();
        }
    }

    public void nextTurn() {
        renderer.render(field, moveCounter);

        for (Action action : turnActions) {
            action.execute();
        }
    }
}
