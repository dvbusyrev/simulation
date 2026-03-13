package com.busyrev.simulation.map;
import com.busyrev.simulation.entity.*;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class SimMapImpl implements SimMap {
    private Map<Position, Entity> entities;
    private List<Entity> entityList;
    private int width;
    private int height;

    public SimMapImpl(int width, int height) {
        entityList = new ArrayList<>();
        entities = new LinkedHashMap<>();
        this.width = width;
        this.height = height;

        int r = 0;

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                entities.put(new Position(j, i), null);
            }
        }

        while (r < (int) ((Math.random() * (width / 2 * height / 2 - width + 1))) + width) {
            int number = (int) (Math.random() * 4);
            switch (number) {
                case 0: entities.put(new Position((int) (Math.random() * width), (int) (Math.random() * height)), new Grass());
                case 1: entities.put(new Position((int) (Math.random() * width), (int) (Math.random() * height)), new Rock());
                case 2: entities.put(new Position((int) (Math.random() * width), (int) (Math.random() * height)), new Tree());
                case 3: entities.put(new Position((int) (Math.random() * width), (int) (Math.random() * height)), new Predator());
                case 4: entities.put(new Position((int) (Math.random() * width), (int) (Math.random() * height)), new Herbivore());
            }
            r++;
        }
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
    public Map<Position, Entity> getEntities() {
        return entities;
    }
}
