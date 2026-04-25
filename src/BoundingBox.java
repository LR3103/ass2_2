import biuoop.DrawSurface;
import java.awt.Color;
/**
 * Represents a rectangular bounding box defined by its center point and dimensions.
 * This class is immutable.
 */
public class BoundingBox extends Shape implements IDrawable {
    private final Point center;
    private final double width;
    private final double height;
    private final Color color; // New color property

    private final Point topLeft;
    private final Point bottomRight;

    private final Line topEdge;
    private final Line rightEdge;
    private final Line bottomEdge;
    private final Line leftEdge;

    // 1. Master Constructor (Has everything: center, width, height, color)
    public BoundingBox(Point center, double width, double height, Color color) {
        this.center = center;
        this.width = width;
        this.height = height;
        this.color = color;

        double halfWidth = width / 2.0;
        double halfHeight = height / 2.0;

        this.topLeft = new Point(center.getX() - halfWidth, center.getY() - halfHeight);
        this.bottomRight = new Point(center.getX() + halfWidth, center.getY() + halfHeight);

        Point topRight = new Point(this.bottomRight.getX(), this.topLeft.getY());
        Point bottomLeft = new Point(this.topLeft.getX(), this.bottomRight.getY());

        // We pass the color down to the lines so the edges match the box's color!
        this.topEdge = new Line(this.topLeft, topRight, color);
        this.rightEdge = new Line(topRight, this.bottomRight, color);
        this.bottomEdge = new Line(this.bottomRight, bottomLeft, color);
        this.leftEdge = new Line(bottomLeft, this.topLeft, color);
    }

    public BoundingBox(int minX, int minY, int maxX, int maxY, Color color){
        this(new Point(minX + (maxX - minX) / 2.0, minY + (maxY - minY) / 2.0), maxX - minX, maxY - minY, color);
    }

    // 2. Center, Width, Height (Without Color -> Defaults to Black)
    public BoundingBox(Point center, double width, double height) {
        this(center, width, height, Color.WHITE);
    }

    // 3. Width, Height AND Color (Calculates center automatically)
    public BoundingBox(double width, double height, Color color) {
        this(new Point(width / 2.0, height / 2.0), width, height, color);
    }

    // 4. Width, Height (Without Color -> Calculates center, Defaults to Black)
    public BoundingBox(double width, double height) {
        this(new Point(width / 2.0, height / 2.0), width, height, Color.BLACK);
    }

    public Color getColor() {
        return color;
    }

    public boolean isPointInside(Point p) {
        double minX = topLeft.getX() - EPSILON;
        double maxX = bottomRight.getX() + EPSILON;
        double minY = topLeft.getY() - EPSILON;
        double maxY = bottomRight.getY() + EPSILON;

        return p.getX() >= minX && p.getX() <= maxX
                && p.getY() >= minY && p.getY() <= maxY;
    }

    public BoundingBox scale(double factor) {
        return new BoundingBox(this.center, this.width * factor, this.height * factor);
    }

    public Line[] getEdges() {
        return new Line[]{topEdge, rightEdge, bottomEdge, leftEdge};
    }

    public Point getCenter() {
        return this.center;
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    public Point getTopLeft() {
        return this.topLeft;
    }

    public Point getBottomRight() {
        return this.bottomRight;
    }

    @Override
    public boolean equalsWithEpsilon(Object other) {
        if (!(other instanceof BoundingBox b)) {
            return false;
        }
        return this.center.equals(b.getCenter())
                && Math.abs(this.width - b.getWidth()) <= EPSILON
                && Math.abs(this.height - b.getHeight()) <= EPSILON;
    }

    public boolean equals(BoundingBox other) {
        return this.equalsWithEpsilon(other);
    }

    /**
     * Draws the bounding box on the given DrawSurface.
     *
     * @param d     the drawing surface
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        // We cast the coordinates and dimensions to integers for the DrawSurface.
        // Using Math.round ensures we map the floating-point values accurately to screen pixels.
        int x = (int) Math.round(this.getTopLeft().getX());
        int y = (int) Math.round(this.getTopLeft().getY());
        int w = (int) Math.round(this.getWidth());
        int h = (int) Math.round(this.getHeight());

        // Changed from drawRectangle to fillRectangle to fill the area
        d.fillRectangle(x, y, w, h);
    }
}