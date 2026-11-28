package com.akvamarinika.simulation.controller;

public interface SimulationController {
    void togglePause();
    void requestStep();
    void stop();
}
