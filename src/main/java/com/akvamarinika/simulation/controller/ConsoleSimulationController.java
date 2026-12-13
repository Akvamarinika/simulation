package com.akvamarinika.simulation.controller;

import com.akvamarinika.simulation.model.Simulation;
import com.akvamarinika.simulation.model.dto.SimulationStateDto;
import com.akvamarinika.simulation.view.input.Command;
import com.akvamarinika.simulation.view.render.Renderer;
import com.akvamarinika.simulation.view.input.CommandInput;

import java.util.concurrent.atomic.AtomicBoolean;

public class ConsoleSimulationController implements SimulationController {
    private static final long TURN_DELAY_MS = 1000;
    private final Simulation simulation;
    private final CommandInput commandInput;
    private final Renderer renderer;
    private final SimulationLifecycle simulationLifecycle;
    private final AtomicBoolean isShowCreaturesInfo = new AtomicBoolean(true);

    public ConsoleSimulationController(Simulation simulation, CommandInput commandInput, Renderer renderer, SimulationLifecycle simulationLifecycle) {
        this.simulation = simulation;
        this.commandInput = commandInput;
        this.renderer = renderer;
        this.simulationLifecycle = simulationLifecycle;
    }

    @Override
    public void startSimulation() {
        simulation.init();
        this.renderCurrentState();
        renderer.renderWelcomeMessage();

        Thread thread = new Thread(this::cycle);
        thread.start();

        processCommands();
        awaitTermination(thread);
    }

    @Override
    public void nextTurn() {
        simulation.nextTurn();
        renderCurrentState();
    }

    @Override
    public void pauseSimulation() {
        simulationLifecycle.pauseSimulation();
    }

    public void resumeSimulation() {
        simulationLifecycle.resumeSimulation();
    }

    public void toggleCreaturesInfo() {
        isShowCreaturesInfo.set(!isShowCreaturesInfo.get());
        simulationLifecycle.requestRefresh();
    }

    private void cycle() {
        try {
            while (simulationLifecycle.canNextTurn()) {
                if (simulationLifecycle.isRefreshRequested()) {
                    renderCurrentState();
                    continue;
                }

                nextTurn();

                if (simulationLifecycle.isStepRequested()) {
                    simulationLifecycle.completeStep();
                }

                if (simulationLifecycle.isRunning()) {
                    Thread.sleep(TURN_DELAY_MS);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void renderCurrentState() {
        SimulationStateDto dto = simulation.getSimulationStateDto();
        renderer.renderField(dto.field());
        renderer.renderMoveCounter(dto.turnCounter());
        renderer.renderCreaturesInfo(isShowCreaturesInfo.get(), dto.field());
    }

    private void processCommands() {
        while (!simulationLifecycle.isStopped()) {
            Command command = commandInput.read();
            executeCommand(command);
        }
    }

    private void executeCommand(Command command) {
        switch (command) {
            case PAUSE -> simulationLifecycle.togglePause();
            case QUIT -> simulationLifecycle.stop();
            case NEXT -> simulationLifecycle.requestStep();
            case INFO -> toggleCreaturesInfo();
        }
    }

    private void awaitTermination(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
