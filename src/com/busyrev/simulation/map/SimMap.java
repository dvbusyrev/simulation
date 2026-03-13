package com.busyrev.simulation.map;

import com.busyrev.simulation.entity.Entity;

import java.util.LinkedHashMap;

public interface SimMap {
    int getWidth();
    int getHeight();

    LinkedHashMap<Position, Entity> getEntities();
}
