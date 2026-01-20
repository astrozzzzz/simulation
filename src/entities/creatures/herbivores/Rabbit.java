package entities.creatures.herbivores;

public class Rabbit extends Herbivore {
    public Rabbit() {
        super("Rabbit", "\uD83D\uDC07", 10);
        this.speed = 1;
        this.sightArea = 3;
    }
}
