package com.busyrev.simulation.sim;
import com.busyrev.simulation.action.*;
import com.busyrev.simulation.map.*;
import com.busyrev.simulation.renderer.*;
import java.util.List;
import java.util.ArrayList;

public class SimulationImpl implements Simulation {
    private SimMap simMap;
    private int stepCounter;
    private Renderer display;
    private List<Action> initActions;
    private List<Action> positionActions;

    private List<Action> turnActions;

    public SimulationImpl(int width, int height) {

        init(width, height);
    }

    public void init(int width, int height) {
        simMap = new SimMapImpl(width, height);

        //init initActions

        for (Action initAction : initActions) {
            initAction.apply();
        }

        //init positionActions

        for (Action positionAction : positionActions) {
            positionAction.apply();
        }

        display = new RendererImpl(simMap);
        start();
    }

    public void nextTurn() {}
    public void start() {
        display.displayMap();
    }
    public void pause() {}
}
