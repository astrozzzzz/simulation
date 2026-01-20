package simulation;

import entities.Entity;

import java.util.*;


public class Pathfinder {
    private Field field;

    public Pathfinder(Field field) {
        this.field = field;
    }

    public Point getRandomPoint(Point initPoint, int range) {
        Random rnd = new Random();
        int attempts = 0;
        int maxAttempts = 100;
        
        while (attempts < maxAttempts) {
            int dx = rnd.nextInt(-range, range + 1);
            int dy = rnd.nextInt(-range, range + 1);
            Point res = new Point(initPoint.x() + dx, initPoint.y() + dy);
            
            if (field.isOnField(res) && field.isPointEmpty(res) && 
                (res.x() != initPoint.x() || res.y() != initPoint.y())) {
                return res;
            }
            attempts++;
        }
        return initPoint;
    }

    public <T extends Entity> Path findEntityInArea(Class<T> entityClass, Point initPoint, int areaRange) {
        Path initPath = new Path(null, initPoint);
        List<Point> visited = new ArrayList<>();
        visited.add(initPoint);

        Queue<Path> queue = new ArrayDeque<>();
        queue.offer(initPath);

        while (!queue.isEmpty()) {
            Path currentPath = queue.poll();
            Point currentPoint = currentPath.point();
            Entity entity = field.getEntity(currentPoint);

            // Проверяем что не ушли за область видимости
            if (currentPoint.getMaxDelta(initPoint) >= areaRange) {
                return null;
            }

            if (entityClass.isInstance(entity)) {
                return currentPath;
            }
            Point[] ways = new Point[]{
                    currentPoint.top(),
                    currentPoint.right(),
                    currentPoint.bottom(),
                    currentPoint.left()
            };
            for (Point point : ways) {
                if (visited.contains(point) || !field.isOnField(point)) {
                    continue;
                }
                
                // Проверяем сущность на этой клетке
                Entity entityOnPoint = field.getEntity(point);
                if (entityOnPoint != null && !entityClass.isInstance(entityOnPoint)) {
                    // Клетка занята не целевой сущностью (камень, дерево и т.д.)
                    continue;
                }

                visited.add(point);
                queue.offer(new Path(currentPath, point));
            }
        }
        return null;
    }

    public List<Point> formatPathToList(Path endPath) {
        List<Point> result = new ArrayList<>();
        Path currentPath = endPath;
        while (currentPath.parent() != null) {
            result.add(currentPath.point());
            currentPath = currentPath.parent();
        }
        return result.reversed();
    }
}
