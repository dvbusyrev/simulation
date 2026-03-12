package com.busyrev.simulation.entity;

public abstract class Creature implements Entity {
    private int health;
    private int speed;
    private int hunger;

    public abstract void makeMove();
    public abstract void perish();
    public abstract void eat();
}


