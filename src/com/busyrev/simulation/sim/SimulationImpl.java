package com.busyrev.simulation.sim;
import com.busyrev.simulation.action.*;
import com.busyrev.simulation.map.*;
import com.busyrev.simulation.renderer.*;

import java.util.ArrayList;

public class SimulationImpl implements Simulation {
    private SimMap simMap;
    private int stepCounter;
    private Renderer display;
    private ArrayList<Action> initActions;
    private ArrayList<Action> turnActions;

    public SimulationImpl(int width, int height) {

        init(width, height);
    }

    public void init(int width, int height) {
        simMap = new SimMapImpl(width, height);
        display = new RendererImpl(simMap);
        start();
    }

    public void nextTurn() {}
    public void start() {
        display.displayMap();
    }
    public void pause() {}
}
