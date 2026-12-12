package com.akvamarinika.simulation;

import com.akvamarinika.simulation.controller.ConsoleSimulationController;
import com.akvamarinika.simulation.model.Simulation;
import com.akvamarinika.simulation.controller.SimulationRunner;
import com.akvamarinika.simulation.model.factory.SimulationFactory;
import com.akvamarinika.simulation.view.*;
import com.akvamarinika.simulation.view.input.CommandInput;
import com.akvamarinika.simulation.view.input.ConsoleCommandInput;
import com.akvamarinika.simulation.view.render.ConsoleRenderer;
import com.akvamarinika.simulation.view.render.Renderer;

public class Main {
    public static void main(String[] args) {
        try {
            CommandInput input = new ConsoleCommandInput();
            Message message = new RusMessage();
            Renderer renderer = new ConsoleRenderer(message);
            SimulationFactory simulationFactory = new SimulationFactory();
            Simulation simulation = simulationFactory.create();
            SimulationRunner simulationRunner = new ConsoleSimulationController(simulation, input, renderer);
            simulationRunner.start();
        } catch (Exception e) {
            System.err.println("Произошла критическая ошибка");
            e.printStackTrace(System.err);
        }
    }
}
