package com.akvamarinika.simulation;

import com.akvamarinika.simulation.controller.ConsoleSimulationController;
import com.akvamarinika.simulation.controller.SimulationController;
import com.akvamarinika.simulation.controller.SimulationLifecycle;
import com.akvamarinika.simulation.model.Simulation;
import com.akvamarinika.simulation.model.factory.SimulationFactory;
import com.akvamarinika.simulation.view.*;
import com.akvamarinika.simulation.view.input.Command;
import com.akvamarinika.simulation.view.input.CommandInput;
import com.akvamarinika.simulation.view.input.ConsoleCommandInput;
import com.akvamarinika.simulation.view.render.ConsoleRenderer;
import com.akvamarinika.simulation.view.render.Renderer;

import java.util.Map;

public class Main {
    private static final Map<Command, String> commandKeys = Map.of(
            Command.PAUSE, "p",
            Command.QUIT, "q",
            Command.NEXT, "n",
            Command.INFO, "i"
    );

    public static void main(String[] args) {
        try {
            Message message = new RusMessage(commandKeys);
            CommandInput input = new ConsoleCommandInput(message, commandKeys);
            Renderer renderer = new ConsoleRenderer(message);
            SimulationFactory simulationFactory = new SimulationFactory();
            Simulation simulation = simulationFactory.create();
            SimulationLifecycle simulationLifecycle = new SimulationLifecycle();
            SimulationController simulationController = new ConsoleSimulationController(simulation, input, renderer, simulationLifecycle);
            simulationController.startSimulation();
        } catch (Exception e) {
            System.err.println("Произошла критическая ошибка");
            e.printStackTrace(System.err);
        }
    }
}
