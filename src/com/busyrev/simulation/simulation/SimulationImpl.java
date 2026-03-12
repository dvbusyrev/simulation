package com.busyrev.simulation.simulation;
import com.busyrev.simulation.action.Action;
import com.busyrev.simulation.map.Map;
import com.busyrev.simulation.renderer.Renderer;

import java.util.ArrayList;

public class SimulationImpl implements Simulation {
    private Map map;
    private int stepCounter;
    private Renderer display;
    private ArrayList<Action> initActions;
    private ArrayList<Action> turnActions;

    public void init() {}
    public void nextTurn() {}
    public void start() {}
    public void pause() {}
}
