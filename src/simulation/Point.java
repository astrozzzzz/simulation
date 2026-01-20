package simulation;

import java.util.Objects;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y) { this.x = x; this.y = y; }

    public int x() { return x; }
    public int y() { return y; }

    public void set(int x, int y) { this.x = x; this.y = y; }
    public void moveBy(int dx, int dy) { this.x += dx; this.y += dy; }

    public int getMaxDelta(Point point) {
        return Math.max(Math.abs(x - point.x()), Math.abs(y - point.y()));
    }

    public Point top() {
        return new Point(x, y + 1);
    }

    public Point right() {
        return new Point(x + 1, y);
    }

    public Point bottom() {
        return new Point(x, y - 1);
    }

    public Point left() {
        return new Point(x - 1, y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
}
