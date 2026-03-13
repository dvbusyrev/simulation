package com.busyrev.simulation.action;
import com.busyrev.simulation.entity.*;
import com.busyrev.simulation.map.*;

public class InitAction implements Action {
    private SimMap map;
    private EntityType type;

    public InitAction(SimMap map, EntityType type) {
        this.map = map;
        this.type = type;
    }

    public void apply() {
        switch (type) {
            case EntityType.ROCK -> map.addEntity(new Rock());
            case EntityType.GRASS -> map.addEntity(new Grass());
            case EntityType.TREE -> map.addEntity(new Tree());
            case EntityType.HERBIVORE -> map.addEntity(new Herbivore());
            case EntityType.PREDATOR -> map.addEntity(new Predator());
        }
    }
}
