package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.factory.SimulationContext;
import com.akvamarinika.simulation.model.action.*;
import com.akvamarinika.simulation.model.field.Field;
import com.akvamarinika.simulation.view.Renderer;
import com.akvamarinika.simulation.view.UserInput;

import java.util.List;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class Simulation implements SimulationController {
    private final List<Action> initActions;
    private final List<Action> turnActions;
    private final Field field;
    private final UserInput userInput;
    private final Renderer renderer;
    private int turnCounter = 0;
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
                            case STEP_REQUESTED -> {nextTurn(); turnCounter++;}
                            case RUNNING -> {nextTurn(); turnCounter++; Thread.sleep(1000);}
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

            command.execute(this);

            if (command == Command.QUIT) {
                break;
            }
        }
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void togglePause() {
        synchronized (monitor) {
            if (status == SimulationStatus.RUNNING) {
                status = SimulationStatus.PAUSED;
            } else if (status == SimulationStatus.PAUSED) {
                status = SimulationStatus.RUNNING;
                monitor.notifyAll();
            }
        }
    }

    @Override
    public void requestStep() {
        synchronized (monitor) {
            if (status == SimulationStatus.PAUSED) {
                status = SimulationStatus.STEP_REQUESTED;
                monitor.notifyAll();
            }
        }
    }

    @Override
    public void stop() {
        synchronized (monitor) {
            status = SimulationStatus.STOPPED;
            monitor.notifyAll();
        }
    }

    private Command readCommand() {
        return userInput.readCommand();
    }

    private void populateField() {
        for (Action action : initActions) {
            action.execute();
        }

        renderer.render(field, turnCounter);
    }

    private void nextTurn() {
        for (Action action : turnActions) {
            action.execute();
        }

        renderer.render(field, turnCounter);
    }
}
