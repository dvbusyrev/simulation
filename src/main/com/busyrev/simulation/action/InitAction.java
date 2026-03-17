package com.busyrev.simulation.action;
import com.busyrev.simulation.entity.*;
import com.busyrev.simulation.map.*;

public class InitAction implements Action {
    private EntityType type;

    public InitAction(EntityType type) {
        this.type = type;
    }

    @Override
    public Entity apply() {
        switch (type) {
            case EntityType.ROCK -> { return new Rock(); }
            case EntityType.GRASS -> { return new Grass(); }
            case EntityType.TREE -> { return new Tree(); }
            case EntityType.HERBIVORE -> { return new Herbivore(); }
            case EntityType.PREDATOR -> { return new Predator(); }
        }
        return null;
    }
}
