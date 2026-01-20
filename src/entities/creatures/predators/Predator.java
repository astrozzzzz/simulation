package entities.creatures.predators;

import entities.creatures.Creature;
import entities.creatures.herbivores.Herbivore;
import simulation.Field;
import simulation.Path;
import simulation.Pathfinder;
import simulation.Point;

import java.util.List;

public class Predator extends Creature {
    protected int attack;

    public Predator(String name, String icon) {
        super(name, icon);
    }

    public void attackPrey(Herbivore prey) {
        prey.removeHealth(attack);
    }

    @Override
    public void makeMove(Field field, Point point) {
        Pathfinder pathfinder = new Pathfinder(field);
        Path pathToPrey = pathfinder.findEntityInArea(Herbivore.class, point, this.sightArea);

        if (pathToPrey == null) {
            // Ходим в случайном направлении если нет жертв рядом
            Point destinationPoint = pathfinder.getRandomPoint(point, this.getSpeed());
            field.moveEntity(point, destinationPoint);
            return;
        }

        List<Point> wayToPrey = pathfinder.formatPathToList(pathToPrey);
        
        // Если жертва рядом (в пределах скорости)
        if (wayToPrey.isEmpty() || wayToPrey.size() <= this.getSpeed()) {
            Point preyPoint = pathToPrey.point();
            Herbivore prey = (Herbivore) field.getEntity(preyPoint);
            
            if (prey != null) {
                this.attackPrey(prey);
                
                // Если жертва умерла - занимаем её место
                if (!prey.isAlive()) {
                    this.gainHealth(10);
                    field.clearPoint(preyPoint);
                    field.moveEntity(point, preyPoint);
                } else {
                    // Жертва жива - двигаемся к ней
                    if (!wayToPrey.isEmpty() && wayToPrey.size() > 1) {
                        field.moveEntity(point, wayToPrey.get(0));
                    }
                }
            }
        } else {
            // Жертва далеко - двигаемся к ней на расстояние speed
            int moveDistance = Math.min(this.getSpeed(), wayToPrey.size());
            field.moveEntity(point, wayToPrey.get(moveDistance - 1));
        }
    }
}
