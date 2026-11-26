package com.akvamarinika.simulation;

import com.akvamarinika.simulation.controller.Simulation;
import com.akvamarinika.simulation.factory.SimulationFactory;

public class Main {
    public static void main(String[] args) {
        SimulationFactory simulationFactory = new SimulationFactory();
        Simulation simulation = simulationFactory.create();
        simulation.start();
    }
}
