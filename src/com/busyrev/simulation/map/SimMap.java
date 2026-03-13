package com.busyrev.simulation.map;
import java.util.Map;
import com.busyrev.simulation.entity.Entity;

public interface SimMap {
    int getWidth();
    int getHeight();
    void addEntity(Entity entity);
    Map<Position, Entity> getEntities();
}
