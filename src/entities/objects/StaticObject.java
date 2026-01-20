package entities.objects;

import entities.Entity;

public abstract class StaticObject extends Entity {
    private final boolean edible;

    public StaticObject(String name, String icon, boolean edible) {
        super(name, icon);
        this.edible = edible;
    }

    public boolean isEdible() { return edible; }
}
