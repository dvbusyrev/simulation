package com.busyrev.simulation.sim;

public interface Simulation {
    void init(int height, int weight);
    void nextTurn();
    void start();
    void pause();
}
