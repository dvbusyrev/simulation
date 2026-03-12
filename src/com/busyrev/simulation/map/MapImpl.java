package com.busyrev.simulation.map;
import com.busyrev.simulation.entity.Entity;

import java.util.LinkedHashMap;

public class MapImpl implements Map {
    private LinkedHashMap<Position, Entity> entities;
    private int width;
    private int height;
}
