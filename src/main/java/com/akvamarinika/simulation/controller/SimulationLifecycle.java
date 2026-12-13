package com.akvamarinika.simulation.controller;

import static com.akvamarinika.simulation.controller.SimulationStatus.*;

public class SimulationLifecycle {
    private final Object monitor = new Object();
    private SimulationStatus status = SimulationStatus.PAUSED;
    private boolean refreshRequested;

    public void pauseSimulation() {
        synchronized (monitor) {
            if (status == SimulationStatus.RUNNING) {
                status = SimulationStatus.PAUSED;
            }
        }
    }

    public void resumeSimulation() {
        synchronized (monitor) {
            if (status == SimulationStatus.PAUSED) {
                status = SimulationStatus.RUNNING;
                monitor.notifyAll();
            }
        }
    }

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

    public void requestStep() {
        synchronized (monitor) {
            if (status == SimulationStatus.PAUSED) {
                status = SimulationStatus.STEP_REQUESTED;
                monitor.notifyAll();
            }
        }
    }

    public void requestRefresh() {
        synchronized (monitor) {
            if (status == SimulationStatus.PAUSED) {
                refreshRequested = true;
                monitor.notifyAll();
            }
        }
    }

    public void stop() {
        synchronized (monitor) {
            status = SimulationStatus.STOPPED;
            monitor.notifyAll();
        }
    }

    public boolean canNextTurn() throws InterruptedException {
        synchronized (monitor) {
            while (status == PAUSED && !refreshRequested) {
                monitor.wait();
            }

            return  status != SimulationStatus.STOPPED;
        }
    }

    public boolean isRefreshRequested() {
        synchronized (monitor) {
            if (refreshRequested) {
                refreshRequested = false;
                return true;
            }

            return false;
        }
    }

    public boolean isRunning() {
        synchronized (monitor) {
            return status == SimulationStatus.RUNNING;
        }
    }

    public boolean isStepRequested() {
        synchronized (monitor) {
            return status == SimulationStatus.STEP_REQUESTED;
        }
    }

    public void completeStep() {
        synchronized (monitor) {
            if (status == SimulationStatus.STEP_REQUESTED) {
                status = SimulationStatus.PAUSED;
            }
        }
    }

    public boolean isStopped() {
        synchronized (monitor) {
            return status == STOPPED;
        }
    }
}
