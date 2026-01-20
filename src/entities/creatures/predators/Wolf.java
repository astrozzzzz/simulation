package entities.creatures.predators;

public class Wolf extends Predator {

    public Wolf() {
        super("Wolf", "\uD83D\uDC3A");
        this.health = 20;
        this.attack = 5;
        this.speed = 2;
        this.sightArea = 5;
    }
}
