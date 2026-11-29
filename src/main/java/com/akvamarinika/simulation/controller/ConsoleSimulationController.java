package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.view.UserInput;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class ConsoleSimulationController implements SimulationController, SimulationRunner {
    private static final long TURN_DELAY_MS = 1000;
    private final Simulation simulation;
    private final UserInput userInput;
    private final Object monitor = new Object();
    private SimulationStatus status = SimulationStatus.RUNNING;

    public ConsoleSimulationController(Simulation simulation, UserInput userInput) {
        this.simulation = simulation;
        this.userInput = userInput;
    }

    @Override
    public void start() {
        simulation.init();
        Thread thread = new Thread(this::cycle);
        thread.start();
        processCommands();
        join(thread);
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

    private void cycle() {
        try {
            while (this.canNextTurn()) {
                simulation.nextTurn();
                if (this.isRunning()) {
                    Thread.sleep(TURN_DELAY_MS);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean canNextTurn() throws InterruptedException {
        synchronized (monitor) {
            while (status == PAUSED) {
                monitor.wait();
            }

            if (status == STOPPED) {
                return false;
            }

            if (status == STEP_REQUESTED) {
                status = SimulationStatus.PAUSED;
            }

            return true;
        }
    }

    private void join(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean isRunning() {
        synchronized (monitor) {
            return status == SimulationStatus.RUNNING;
        }
    }

    private void processCommands() {
        while (!isStopped()) {
            Command command = userInput.readCommand();
            if (command != null) {
                command.execute(this);
            }
        }
    }

    private boolean isStopped() {
        synchronized (monitor) {
            return status == STOPPED;
        }
    }
}
