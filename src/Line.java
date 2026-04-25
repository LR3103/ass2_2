import biuoop.DrawSurface;
import java.awt.Color;

/**
 * Represents a finite line segment in a 2D space.
 */
public class Line extends GeometricLine implements IDrawable {

    private final Point start;
    private final Point end;
    private final Color color; // New color property


    // Main constructor with color
    public Line(Point start, Point end, Color color) {
        super(
                end.getY() - start.getY(),
                start.getX() - end.getX(),
                (end.getX() * start.getY()) - (start.getX() * end.getY())
        );
        if (start.equals(end)) {
            throw new IllegalArgumentException("A line cannot be created from two identical points.");
        }
        this.start = start;
        this.end = end;
        this.color = color;
    }

    // Overloaded constructor (defaults to Black)
    public Line(Point start, Point end) {
        this(start, end, Color.BLACK);
    }

    // Constructor with angle and color
    public Line(Point start, double length, double angleInDegrees, Color color) {
        this(
                start,
                new Point(
                        start.getX() + (length * Math.cos(Math.toRadians(angleInDegrees))),
                        start.getY() + (length * Math.sin(Math.toRadians(angleInDegrees)))
                ),
                color
        );
    }

    // Overloaded constructor with angle (defaults to Black)
    public Line(Point start, double length, double angleInDegrees) {
        this(start, length, angleInDegrees, Color.BLACK);
    }

    public Line(Line other) {
        this(new Point(other.start()), new Point(other.end()), other.getColor());
    }

    public Line(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    public double length() {
        return this.start.distance(this.end);
    }

    public Point middle() {
        double middleX = (this.end.getX() + this.start.getX()) / 2;
        double middleY = (this.end.getY() + this.start.getY()) / 2;
        return new Point(middleX, middleY);
    }

    public Point start() {
        return this.start;
    }

    public Point end() {
        return this.end;
    }

    private boolean isOverlapping(Line other) {
        boolean otherInThis = this.isPointInLine(other.start()) || this.isPointInLine(other.end());
        boolean thisInOther = other.isPointInLine(this.start()) || other.isPointInLine(this.end());
        return otherInThis || thisInOther;
    }


    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.drawLine(
                (int) Math.round(this.start().getX()),
                (int) Math.round(this.start().getY()),
                (int) Math.round(this.end().getX()),
                (int) Math.round(this.end().getY())
        );
    }

    @Override
    public Boolean isPointInLine(Point p) {
        if (p == null) return false;

        double maxX = Math.max(this.start().getX(), this.end().getX()) + EPSILON;
        double minX = Math.min(this.start().getX(), this.end().getX()) - EPSILON;

        double maxY = Math.max(this.start().getY(), this.end().getY()) + EPSILON;
        double minY = Math.min(this.start().getY(), this.end().getY()) - EPSILON;

        return super.isPointInLine(p)
                && minX <= p.getX() && p.getX() <= maxX
                && minY <= p.getY() && p.getY() <= maxY;
    }

    public Point intersectionWith(Line other) {
        if (super.equals(other)) {
            if (this.start().equals(other.start()) || this.start().equals(other.end())) {
                return this.start();
            }
            if (this.end().equals(other.start()) || this.end().equals(other.end())) {
                return this.end();
            }
            return null;
        }

        if (!super.isIntersecting(other)) {
            return null;
        }

        Point intersection = super.intersectionWith(other);

        if (intersection != null && this.isPointInLine(intersection) && other.isPointInLine(intersection)) {
            return intersection;
        }

        return null;
    }

    public boolean isIntersecting(Line other) {
        if (!super.isIntersecting(other)) {
            return false;
        }
        Point intersection = this.intersectionWith(other);
        return (intersection != null) || (super.equals(other) && this.isOverlapping(other));
    }

    public boolean isIntersecting(Line other1, Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2);
    }

    public boolean onTheSameGeometricLine(GeometricLine other) {
        return super.equals(other);
    }

    public Color getColor() { return this.color; } // Getter for color

    public boolean equals(Line other) {
        return super.equals(other)
                && ((this.start().equals(other.start()) && this.end().equals(other.end()))
                || (this.start().equals(other.end()) && this.end().equals(other.start())));
    }
}