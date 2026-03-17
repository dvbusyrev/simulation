package com.busyrev.simulation.map;
import com.busyrev.simulation.entity.*;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class SimMapImpl implements SimMap {
    private Map<Position, Entity> entityMap;
    private List<Entity> entityList;
    private int width;
    private int height;

    public SimMapImpl(int width, int height) {
        entityList = new ArrayList<>();
        entityMap = new LinkedHashMap<>();
        this.width = width;
        this.height = height;
    }

    @Override
    public void addEntity(Entity entity) {
        entityList.add(entity);
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public Map<Position, Entity> getEntityMap() {
        return entityMap;
    }
    @Override
    public List<Entity> getEntityList() {
        return entityList;
    }

    @Override
    public void positionEntity(Entity entity, int x, int y) {
        entityMap.put(new Position(x, y), entity);
    }
}
