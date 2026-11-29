package com.akvamarinika.simulation;

import com.akvamarinika.simulation.controller.ConsoleSimulationController;
import com.akvamarinika.simulation.controller.Simulation;
import com.akvamarinika.simulation.controller.SimulationRunner;
import com.akvamarinika.simulation.factory.SimulationFactory;
import com.akvamarinika.simulation.view.InputConsole;
import com.akvamarinika.simulation.view.UserInput;

public class Main {
    public static void main(String[] args) {
        UserInput input = new InputConsole();
        SimulationFactory simulationFactory = new SimulationFactory();
        Simulation simulation = simulationFactory.create();
        SimulationRunner simulationRunner = new ConsoleSimulationController(simulation, input);
        simulationRunner.start();
    }
}
