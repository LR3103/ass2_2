public abstract class Shape {
    protected static final double EPSILON = 0.001;

    /**
     * Checks if two values are equal within epsilon tolerance.
     */
    protected boolean isEffectivelyEqual(double a, double b) {
        return Math.abs(a - b) <= EPSILON;
    }

    /**
     * Checks if a value is strictly smaller than a threshold,
     * ignoring floating-point noise.
     */
    protected boolean isEffectivelyLess(double val, double threshold) {
        return val < threshold - EPSILON;
    }

    /**
     * Checks if a value is strictly greater than a threshold,
     * ignoring floating-point noise.
     */
    protected boolean isEffectivelyGreater(double val, double threshold) {
        return val > threshold + EPSILON;
    }

    public abstract boolean equalsWithEpsilon(Object other);
}