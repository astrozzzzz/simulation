package simulation;

import entities.Entity;
import entities.creatures.Creature;
import entities.creatures.herbivores.Rabbit;
import entities.creatures.predators.Wolf;
import entities.objects.Rock;
import entities.objects.Tree;

import java.util.*;

public class Field {
    private Map<Point, Entity> field;
    private int n, m;
    private static final int STATIC_OBJECTS_PERCENT = 20;
    private static final int PREDATOR_PERCENT = 5;
    private static final int HERBIVORE_PERCENT = 10;

    public Field(int n, int m) {
        this.n = n;
        this.m = m;
        this.field = new HashMap<>();
        initField(n, m);
    }

    public int[] getFieldSize() {
        return new int[]{n, m};
    }

    public boolean isOnField(Point point) {
        if (point.x() < 0 || point.x() > n - 1) {
            return false;
        } else return point.y() >= 0 && point.y() <= m - 1;
    }

    public Entity getEntity(Point point) {
        return field.get(point);
    }

    public Map<Point, Creature> getCreaturesWithPoints() {
        Map<Point, Creature> creatures = new HashMap<>();

        for (Point point : field.keySet()) {
            Entity ent = field.get(point);
            if (ent instanceof Creature) {
                creatures.put(point, (Creature) ent);
            }
        }

        return creatures;
    }

    public boolean isPointEmpty(Point point) {
        return field.get(point) == null;
    }

    public void setEntity(Point point, Entity entity) {
        field.put(point, entity);
    }

    public void clearPoint(Point point) {
        if (!Objects.equals(field.get(point), null)) {
            field.remove(point);
        }
    }

    public void clearField() {
        field.clear();
    }

    public boolean moveEntity(Point initPoint, Point newPoint) {
        Entity entity = field.get(initPoint);
        if (Objects.equals(entity, null)) {
            System.out.println("Error while moving entity: entity doesn't exist on point " + initPoint.toString());
            return false;
        }
        if (Objects.equals(field.get(newPoint), null)) {
            field.remove(initPoint);
            field.put(newPoint, entity);
            return true;
        }
        System.out.println("Error while moving entity: point " + initPoint.toString() + "is already occupied");
        return false;
    }

    /**
     * Заполняет массив
     *
     * @param n длина
     * @param m высота
     */
    public void initField(int n, int m) {
        clearField();

        int totalCells = n * m;
        Random rnd = new Random();

        // Сколько объектов будет в зависимости от размера карты
        int staticObjectsCount = (int) (double) (totalCells * STATIC_OBJECTS_PERCENT / 100);
        int predatorsCount = (int) (double) (totalCells * PREDATOR_PERCENT / 100);
        int herbivoreCount = (int) (double) (totalCells * HERBIVORE_PERCENT / 100);
        int rocksCount = rnd.nextInt(0, staticObjectsCount);
        int treeCount = staticObjectsCount - rocksCount;

        // Заполняем
        List<Point> pointsList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                pointsList.add(new Point(i, j));
            }
        }

        Collections.shuffle(pointsList);

        for (Point point : pointsList) {
            if (predatorsCount != 0) {
                field.put(point, new Wolf());
                predatorsCount--;
            } else if (herbivoreCount != 0) {
                field.put(point, new Rabbit());
                herbivoreCount--;
            } else if (rocksCount != 0) {
                field.put(point, new Rock());
                rocksCount--;
            } else if (treeCount != 0) {
                field.put(point, new Tree());
                treeCount--;
            } else {
                break;
            }
        }

    }
}
