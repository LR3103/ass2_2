import biuoop.DrawSurface;
import java.awt.Color;
import java.util.Random;

/**
 * Represents an immutable point in a 2D space.
 */
public class Point extends Shape implements IDrawable {
    private final double x;
    private final double y;
    private final Color color; // New color property

    // Main constructor with color
    public Point(double x, double y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    // Overloaded constructor (defaults to Black)
    public Point(double x, double y) {
        this(x, y, Color.BLACK);
    }

    // Copy constructor (copies the color too)
    public Point(Point p) {
        this(p.getX(), p.getY(), p.getColor());
    }

    public static Point getRandomPointInBounds(BoundingBox box, Random rand) {
        Point topLeft = box.getTopLeft();
        Point bottomRight = box.getBottomRight();

        double minX = Math.min(topLeft.getX(), bottomRight.getX());
        double maxX = Math.max(topLeft.getX(), bottomRight.getX());
        double minY = Math.min(topLeft.getY(), bottomRight.getY());
        double maxY = Math.max(topLeft.getY(), bottomRight.getY());

        double randomX = minX + (rand.nextDouble() * (maxX - minX));
        double randomY = minY + (rand.nextDouble() * (maxY - minY));

        return new Point(randomX, randomY); // Defaults to Black
    }

    public double distance(Point other) {
        double deltaX = this.getX() - other.getX();
        double deltaY = this.getY() - other.getY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    @Override
    public boolean equalsWithEpsilon(Object other) {
        if (!(other instanceof Point p)) {
            return false;
        }
        return Math.abs(this.x - p.x) <= EPSILON
                && Math.abs(this.y - p.y) <= EPSILON;
    }

    public boolean equals(Point other) {
        return this.equalsWithEpsilon(other);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }
    public Color getColor() { return this.color; } // Getter for color

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillCircle((int) Math.round(this.getX()), (int) Math.round(this.getY()), 3);
    }
}