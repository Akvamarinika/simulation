package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.model.Simulation;
import com.akvamarinika.simulation.model.dto.SimulationStateDto;
import com.akvamarinika.simulation.view.input.Command;
import com.akvamarinika.simulation.view.render.Renderer;
import com.akvamarinika.simulation.view.input.CommandInput;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class ConsoleSimulationController implements SimulationController, SimulationRunner {
    private static final long TURN_DELAY_MS = 1000;
    private final Simulation simulation;
    private final CommandInput commandInput;
    private final Renderer renderer;
    private final Object monitor = new Object();
    private SimulationStatus status = SimulationStatus.PAUSED;
    private boolean isShowCreaturesInfo = true;

    public ConsoleSimulationController(Simulation simulation, CommandInput commandInput, Renderer renderer) {
        this.simulation = simulation;
        this.commandInput = commandInput;
        this.renderer = renderer;
    }

    @Override
    public void start() {
        simulation.init();
        SimulationStateDto dto = simulation.getSimulationStateDto();
        renderer.renderField(dto.field());
        renderer.renderMoveCounter(dto.turnCounter());
        Thread thread = new Thread(this::cycle);
        thread.start();
        renderer.renderWelcomeMessage();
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

    @Override
    public void toggleCreaturesInfo() {
        synchronized (monitor) {
            isShowCreaturesInfo = !isShowCreaturesInfo;
            monitor.notifyAll();
        }

    }

    private void cycle() {
        try {
            while (this.canNextTurn()) {
                simulation.nextTurn();
                SimulationStateDto dto = simulation.getSimulationStateDto();
                renderer.renderField(dto.field());
                renderer.renderMoveCounter(dto.turnCounter());
                renderer.renderCreaturesInfo(isShowCreaturesInfo, dto.field());
                if (this.isRunning()) {
                    Thread.sleep(TURN_DELAY_MS);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void executeCommand(Command command) {
        switch (command) {
            case PAUSE -> togglePause();
            case QUIT -> stop();
            case NEXT -> requestStep();
            case INFO -> toggleCreaturesInfo();
            default -> renderer.renderUnknownCommand();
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
            commandInput.readCommand()
                    .ifPresent(this::executeCommand);
        }
    }

    private boolean isStopped() {
        synchronized (monitor) {
            return status == STOPPED;
        }
    }
}
