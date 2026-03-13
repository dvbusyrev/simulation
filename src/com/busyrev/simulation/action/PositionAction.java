package com.busyrev.simulation.action;

import com.busyrev.simulation.entity.*;
import com.busyrev.simulation.map.SimMap;

public class PositionAction implements Action {
    private SimMap map;
    private Entity entity;
    private int x;
    private int y;

    public PositionAction(SimMap map, Entity entity, int x, int y) {
        this.map = map;
        this.entity = entity;
        this.x = x;
        this.y = y;
    }

    @Override
    public void apply() {
        map.positionEntity(entity, x, y);
    }
}
