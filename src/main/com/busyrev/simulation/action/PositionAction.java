package com.busyrev.simulation.action;

import com.busyrev.simulation.entity.*;
import com.busyrev.simulation.map.SimMap;

public class PositionAction implements Action {
    private SimMap map;
    private Entity entity;
    private int x;
    private int y;

    public PositionAction(int x, int y, SimMap map, Entity entity) {
        this.map = map;
        this.entity = entity;
        this.x = x;
        this.y = y;
    }

    @Override
    public Entity apply() {
        map.positionEntity(entity, x, y);
        return null;
    }
}
