package com.busyrev.simulation.sim;
import com.busyrev.simulation.action.*;
import com.busyrev.simulation.map.*;
import com.busyrev.simulation.renderer.*;
import com.busyrev.simulation.entity.*;

import java.util.*;

public class SimulationImpl implements Simulation {
    private SimMap map;
    private int width;
    private int height;
    private int stepCounter;
    private Renderer display;
    private Deque<Action> initActions;
    private Deque<Action> turnActions;

    public SimulationImpl(int width, int height) {
        this.width = width;
        this.height = height;

        map = new SimMapImpl(width, height);

        initActions = new ArrayDeque<>();

        display = new ConsoleRenderer(map);

        int entityPercent = 10;

        initStartingState(entityPercent);

        start();
    }

    private void initStartingState(int entityPercent) {

        initActions.addAll(initStartEntities(width, height, entityPercent));

        List<Entity> entities = new ArrayList<>();

        while (!initActions.isEmpty()) {
            Action initAction = initActions.poll();
            entities.add(initAction.apply());
        }

        initActions.addAll(buildPositionActions(width, height, map, entities));

        while (!initActions.isEmpty()) {
            Action positionAction = initActions.poll();
            positionAction.apply();
        }
    }

    private Deque<Action> initStartEntities(int width, int height, int entityPercent) {
        Deque<Action> actionStack = new ArrayDeque<>();

        int placeNumber = width * height * entityPercent / 100;
        int entityQuantity = placeNumber / EntityType.values().length;

        for (EntityType type : EntityType.values()) {
            for (int i = 0; i < entityQuantity; i++) {
                actionStack.offer(new InitAction(type));
            }
        }
        return actionStack;
    }

    private Deque<Action> buildPositionActions(int width, int height, SimMap map, List<Entity> entityList) {
        Deque<Action> actionStack = new ArrayDeque<>();
        Map<Position, Entity> entityMap = new HashMap(map.getEntityMap());
        int x = 0;
        int y = 0;
        for (Entity entity : entityList) {
            while (entityMap.get(new Position(x, y)) != null) {
                x = (int) (Math.random() * width);
                y = (int) (Math.random() * height);
            }
            entityMap.put(new Position(x, y), entity);
            actionStack.offer(new PositionAction(x, y, map, entity));
        }
        return actionStack;
    }

    public void start() {
        display.displayMap();
    }

    public void nextTurn() {}

    public void pause() {}
}
