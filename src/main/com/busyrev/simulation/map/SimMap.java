package com.busyrev.simulation.map;
import java.util.Map;
import java.util.List;
import com.busyrev.simulation.entity.Entity;

public interface SimMap {
    int getWidth();
    int getHeight();
    void addEntity(Entity entity);
    Map<Position, Entity> getEntityMap();
    List<Entity> getEntityList();
    void positionEntity(Entity entity, int x, int y);
}
