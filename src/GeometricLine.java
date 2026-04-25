/**
 * Represents an infinite geometric line in a 2D space.
 */
public abstract class GeometricLine extends Shape {

    private final double a;
    private final double b;
    private final double c;

    public GeometricLine(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getDet(GeometricLine other) {
        return (this.a * other.b) - (other.a * this.b);
    }

    public boolean isIntersecting(GeometricLine other) {
        double det = getDet(other);
        if (!isEffectivelyEqual(det, 0)) {
            return true;
        }
        return this.equals(other);
    }

    protected boolean isEffectivelyEqual(double val1, double val2) {
        return Math.abs(val1 - val2) <= EPSILON;
    }

    public Boolean isPointInLine(Point p) {
        double equationResult = (this.a * p.getX()) + (this.b * p.getY()) + this.c;
        return Math.abs(equationResult) <= EPSILON;
    }

    public Point intersectionWith(GeometricLine other) {
        double det = getDet(other);
        if (!isEffectivelyEqual(det, 0)) {
            double x = (this.b * other.c - other.b * this.c) / det;
            double y = (other.a * this.c - this.a * other.c) / det;
            return new Point(x, y);
        }
        return null;
    }

    public boolean isParallel(GeometricLine other) {
        double det = getDet(other);
        return isEffectivelyEqual(det, 0);
    }

    @Override
    public boolean equalsWithEpsilon(Object other) {
        if (!(other instanceof GeometricLine o)) {
            return false;
        }
        return isEffectivelyEqual(this.a * o.b, this.b * o.a)
                && isEffectivelyEqual(this.a * o.c, this.c * o.a)
                && isEffectivelyEqual(this.b * o.c, this.c * o.b);
    }

    public boolean equals(GeometricLine other) {
        return equalsWithEpsilon(other);
    }
}