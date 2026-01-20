package entities.creatures;

import entities.Entity;
import simulation.Field;
import simulation.Point;

public abstract class Creature extends Entity {
    protected int health;
    protected boolean isAlive = true;
    protected int speed;
    protected int hunger = 0;
    protected int sightArea;

    public Creature(String name, String icon) {
        super(name, icon);
        this.health = 10;
    }
    
    public Creature(String name, String icon, int health) {
        super(name, icon);
        this.health = health;
    }

    public void removeHealth(int amount) {
        if (this.isAlive && health > amount) {
            this.health -= amount;
            return;
        }
        this.isAlive = false;
        this.health = 0;
    }

    public int gainHealth(int amount) {
        this.health += amount;
        return this.health;
    }

    public abstract void makeMove(Field field, Point point);

    public int getHealth() { return this.health; }

    public int getSpeed() { return this.speed; }

    public boolean isAlive() { return this.isAlive; }

    public int getHunger() {
        return this.hunger;
    }

    public int addHunger(int amount) {
        this.hunger = Math.min(10, this.hunger + amount);
        return this.hunger;
    }

    public int removeHunger(int amount) {
        this.hunger = Math.max(0, this.hunger - amount);
        return this.hunger;
    }
}
