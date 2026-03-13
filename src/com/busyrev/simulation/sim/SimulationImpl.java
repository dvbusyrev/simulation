package com.busyrev.simulation.sim;
import com.busyrev.simulation.action.*;
import com.busyrev.simulation.map.*;
import com.busyrev.simulation.renderer.*;
import com.busyrev.simulation.entity.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;


public class SimulationImpl implements Simulation {
    private SimMap simMap;
    private int stepCounter;
    private Renderer display;
    private List<Action> initActions;
    private List<Action> turnActions;

    public SimulationImpl(int width, int height) {
        simMap = new SimMapImpl(width, height);
        initActions = new ArrayList<>();
        initActions.addAll(buildInitActions(70));
        for (Action initAction : initActions) {
            initAction.apply();
        }
        initActions.clear();
        initActions.addAll(buildPositionActions());

        for (Action initAction : initActions) {
            initAction.apply();
        }

        display = new RendererImpl(simMap);
        start();
    }

    private List<Action> buildInitActions(int fullnessPercent) {
        List<Action> actionList = new ArrayList<>();

        int width = simMap.getWidth();
        int height = simMap.getHeight();
        int placeNumber = width * height * fullnessPercent / 100;
        int entityQuantity = placeNumber / EntityType.values().length;

        for (EntityType type : EntityType.values()) {
            for (int i = 0; i < entityQuantity; i++) {
                actionList.add(new InitAction(simMap, type));
            }
        }
        return actionList;
    }

    private List<Action> buildPositionActions() {
        List<Action> actionList = new ArrayList<>();

        List<Entity> entityList = simMap.getEntityList();
        Map<Position, Entity> entityMap = simMap.getEntityMap();

        int width = simMap.getWidth();
        int height = simMap.getHeight();
        int x = (int) (Math.random() * width);
        int y = (int) (Math.random() * height);
        for (Entity entity : entityList) {
            while (entityMap.get(new Position(x, y)) != null) {
                x = (int) (Math.random() * width);
                y = (int) (Math.random() * height);
            }
            actionList.add(new PositionAction(simMap, entity, x, y));
        }
        return actionList;
    }

    public void nextTurn() {}
    public void start() {
        display.displayMap();
    }
    public void pause() {}
}
