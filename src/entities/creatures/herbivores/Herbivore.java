package entities.creatures.herbivores;

import entities.creatures.Creature;
import simulation.Field;
import simulation.Point;

public class Herbivore extends Creature {

    public Herbivore(String name, String icon, int health) {
        super(name, icon, health);
    }

    @Override
    public void makeMove(Field field, Point point) {
        simulation.Pathfinder pathfinder = new simulation.Pathfinder(field);
        
        // Просто двигаемся в случайном направлении
        Point destinationPoint = pathfinder.getRandomPoint(point, this.getSpeed());
        if (!destinationPoint.equals(point)) {
            field.moveEntity(point, destinationPoint);
        }
    }
}
