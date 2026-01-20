package entities;

public abstract class Entity {
    private final String name;
    private final String icon;

    public Entity(String name, String icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() { return this.name; }

    public String getIcon() { return this.icon; }

}
