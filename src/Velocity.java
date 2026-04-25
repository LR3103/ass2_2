public class Velocity {
    private final double dx;
    private final double dy;

    // constructor
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    // copy constructor
    public Velocity(Velocity v) {
        this.dx = v.dx;
        this.dy = v.dy;
    }

    // Take a point with position (x,y) and return a new point
    // with position (x+dx, y+dy)
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + this.dx, p.getY() + this.dy, p.getColor());
    }

    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // Convert angle from degrees to radians, subtracting 90 so 0 is UP
        double radians = Math.toRadians(angle - 90);
        double dx = Math.cos(radians) * speed;
        double dy = Math.sin(radians) * speed;
        return new Velocity(dx, dy);
    }

    public double getDx() {
        return this.dx;
    }

    public double getDy() {
        return this.dy;
    }
}
