import biuoop.DrawSurface;
import java.awt.Color;
import java.util.List;

public class Ball extends AbstractFrameObject {
    private Point center;
    private Point previousCenter;
    private double radius;
    private Color color;

    // Original Constructor
    public Ball(Point center, double radius, Color color) {
        super();
        this.center = center;
        this.previousCenter = center; // Initially the same as the starting position
        this.radius = radius;
        this.color = color;
    }

    // Additional Constructor that takes an array of additional colliders
    public Ball(Point center, double radius, Color color, ICollidable[] extraColliders) {
        this(center, radius, color); // Call original constructor
        
        if (extraColliders != null) {
            for (ICollidable collider : extraColliders) {
                this.addAdditionalCollider(collider);
            }
        }
    }

    public Point getCenter() {
        return new Point(this.center);
    }

    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public void validateInsideFrame(IFrame frame) {
        BoundingBox frameBox = frame.getBBox();
        if (frameBox == null) return;
        
        double originalRadius = this.radius;
        
        if (this.radius <= 10) {
            this.radius = 10;
        }
        
        double maxRadius = Math.min(frameBox.getWidth(), frameBox.getHeight()) / 2.0;
        if (this.radius > maxRadius) {
            this.radius = Math.floor(maxRadius);
        }
        
        if (this.radius != originalRadius) {
            System.out.println("Warning: Ball size was modified. New size: " + this.radius);
        }
    }

    @Override
    public void update() {
        this.moveOneStep();
    }


    @Override
    public boolean isCollidesWith(IFrame other) {
        if (this.parentFrame == other) {
            return isCollidesWithParentFrame(other);
        } else {
            return isCollidesWithNonParentFrame(other);
        }
    }

    private boolean isCollidesWithParentFrame(IFrame parentFrame) {
        BoundingBox frameBox = parentFrame.getBBox();
        if (frameBox == null) return false;

        // If the center is outside the bounds, it has collided with the frame
        if (!frameBox.isPointInside(this.center)) {
            return true;
        }

        // Check if the ball's center plus radius is outside the box (touching the edges)
        Point topLeft = frameBox.getTopLeft();
        Point bottomRight = frameBox.getBottomRight();
        
        double x = this.center.getX();
        double y = this.center.getY();
        
        if (this.center.isEffectivelyEqual(x - this.radius, topLeft.getX()) ||
            this.center.isEffectivelyEqual(x + this.radius, bottomRight.getX()) ||
            this.center.isEffectivelyLess(x - this.radius, topLeft.getX()) ||
            this.center.isEffectivelyGreater(x + this.radius, bottomRight.getX())) {
            return true;
        }

        return this.center.isEffectivelyEqual(y - this.radius, topLeft.getY()) ||
                this.center.isEffectivelyEqual(y + this.radius, bottomRight.getY()) ||
                this.center.isEffectivelyLess(y - this.radius, topLeft.getY()) ||
                this.center.isEffectivelyGreater(y + this.radius, bottomRight.getY());
    }

    private boolean isCollidesWithNonParentFrame(IFrame otherFrame) {
        BoundingBox box = otherFrame.getBBox();
        if (box == null) return false;

        // Use current center and velocity to project the path
        double currentX = this.center.getX();
        double currentY = this.center.getY();
        double dx = this.getVelocity().getDx();
        double dy = this.getVelocity().getDy();

        // Expand the box by the ball's radius
        double minX = box.getTopLeft().getX() - this.radius;
        double maxX = box.getBottomRight().getX() + this.radius;
        double minY = box.getTopLeft().getY() - this.radius;
        double maxY = box.getBottomRight().getY() + this.radius;

        // Calculate time of intersection (t) on X axis
        double tNearX = (dx != 0) ? (minX - currentX) / dx : Double.NEGATIVE_INFINITY;
        double tFarX  = (dx != 0) ? (maxX - currentX) / dx : Double.POSITIVE_INFINITY;
        if (tNearX > tFarX) { double temp = tNearX; tNearX = tFarX; tFarX = temp; }

        // Calculate time of intersection (t) on Y axis
        double tNearY = (dy != 0) ? (minY - currentY) / dy : Double.NEGATIVE_INFINITY;
        double tFarY  = (dy != 0) ? (maxY - currentY) / dy : Double.POSITIVE_INFINITY;
        if (tNearY > tFarY) { double temp = tNearY; tNearY = tFarY; tFarY = temp; }

        // Safety checks for perfectly vertical/horizontal zero-velocity movement
        if (dx == 0 && (currentX < minX || currentX > maxX)) { tNearX = Double.POSITIVE_INFINITY; tFarX = Double.NEGATIVE_INFINITY; }
        if (dy == 0 && (currentY < minY || currentY > maxY)) { tNearY = Double.POSITIVE_INFINITY; tFarY = Double.NEGATIVE_INFINITY; }

        double tNear = Math.max(tNearX, tNearY);
        double tFar = Math.min(tFarX, tFarY);

        // If tNear is between 0 and 1, the collision happens THIS frame
        return tNear <= tFar && tNear >= 0.0 && tNear <= 1.0;
    }

    @Override
    public void onCollideWith(IFrame other) {
        if (this.parentFrame == other) {
            onCollideWithParentFrame(other);
        } else {
            onCollideWithNonParentFrame(other);
        }
    }

    private void onCollideWithNonParentFrame(IFrame otherFrame) {
        BoundingBox box = otherFrame.getBBox();
        if (box == null) return;

        double currentX = this.center.getX();
        double currentY = this.center.getY();
        double dx = this.getVelocity().getDx();
        double dy = this.getVelocity().getDy();

        double minX = box.getTopLeft().getX() - this.radius;
        double maxX = box.getBottomRight().getX() + this.radius;
        double minY = box.getTopLeft().getY() - this.radius;
        double maxY = box.getBottomRight().getY() + this.radius;

        double tNearX = (dx != 0) ? (minX - currentX) / dx : Double.NEGATIVE_INFINITY;
        double tFarX  = (dx != 0) ? (maxX - currentX) / dx : Double.POSITIVE_INFINITY;
        if (tNearX > tFarX) { double temp = tNearX; tNearX = tFarX; tFarX = temp; }

        double tNearY = (dy != 0) ? (minY - currentY) / dy : Double.NEGATIVE_INFINITY;
        double tFarY  = (dy != 0) ? (maxY - currentY) / dy : Double.POSITIVE_INFINITY;
        if (tNearY > tFarY) { double temp = tNearY; tNearY = tFarY; tFarY = temp; }

        double tNear = Math.max(tNearX, tNearY);

        // Determine the exact impact coordinates
        double impactX = currentX + dx * tNear;
        double impactY = currentY + dy * tNear;

        // Nudge the ball back slightly (0.001) so it doesn't get stuck mathematically on the boundary
        this.center = new Point(impactX - (dx * 0.001), impactY - (dy * 0.001), this.color);

        // If the largest near time came from the Y-axis, we hit the Top or Bottom
        if (tNear == tNearY) {
            this.setVelocity(dx, -dy);
        } else {
            // Otherwise, we hit the Left or Right
            this.setVelocity(-dx, dy);
        }
    }

    private void onCollideWithParentFrame(IFrame parentFrame) {
        BoundingBox frameBox = parentFrame.getBBox();
        if (frameBox == null) return;
        
        Point topLeft = frameBox.getTopLeft();
        Point bottomRight = frameBox.getBottomRight();
        
        double x = this.center.getX();
        double y = this.center.getY();
        
        double newDx = this.getVelocity().getDx();
        double newDy = this.getVelocity().getDy();
        
        // Clamp X and invert X velocity if hitting left/right edges
        if (this.center.isEffectivelyLess(x - this.radius, topLeft.getX()) ||
            this.center.isEffectivelyEqual(x - this.radius, topLeft.getX())) {
            x = topLeft.getX() + this.radius;
            newDx = Math.abs(newDx); // Move right
        } else if (this.center.isEffectivelyGreater(x + this.radius, bottomRight.getX()) ||
                   this.center.isEffectivelyEqual(x + this.radius, bottomRight.getX())) {
            x = bottomRight.getX() - this.radius;
            newDx = -Math.abs(newDx); // Move left
        }
        
        // Clamp Y and invert Y velocity if hitting top/bottom edges
        if (this.center.isEffectivelyLess(y - this.radius, topLeft.getY()) ||
            this.center.isEffectivelyEqual(y - this.radius, topLeft.getY())) {
            y = topLeft.getY() + this.radius;
            newDy = Math.abs(newDy); // Move down
        } else if (this.center.isEffectivelyGreater(y + this.radius, bottomRight.getY()) ||
                   this.center.isEffectivelyEqual(y + this.radius, bottomRight.getY())) {
            y = bottomRight.getY() - this.radius;
            newDy = -Math.abs(newDy); // Move up
        }
        
        // Clamp to a line connecting previousCenter and the current (out of bounds) center
        // This effectively simulates clamping to the exact border on the path of motion
        this.center = new Point(x, y, this.color);
        this.setVelocity(newDx, newDy);
    }



    @Override
    public void moveOneStep() {
        this.previousCenter = this.center;
        boolean hitInnerBlock = false;

        // 1. Check all inner colliders (boxes)
        List<ICollidable> colliders = this.getAdditionalColliders();
        if (colliders != null) {
            for (ICollidable collider : colliders) {
                // Note: Assuming your colliders can be cast to IFrame or you change the signature
                if (collider instanceof IFrame frameCollider) {
                    if (this.isCollidesWithNonParentFrame(frameCollider)) {
                        this.onCollideWithNonParentFrame(frameCollider);
                        hitInnerBlock = true;
                        break; // Important: Stop checking after the first hit to avoid erratic multi-bounces
                    }
                }
            }
        }

        // 2. If no inner blocks were hit, move normally
        if (!hitInnerBlock) {
            this.center = this.getVelocity().applyToPoint(this.center);
        }

        // 3. Finally, check bounds against the parent frame
        if (this.parentFrame != null && this.isCollidesWithParentFrame(this.parentFrame)) {
            this.onCollideWithParentFrame(this.parentFrame);
        }
    }

    @Override
    public BoundingBox getBBox() {
        return new BoundingBox(this.center, this.radius * 2, this.radius * 2, this.color);
    }

    @Override
    public Point getCenterPoint(){
        return this.getCenter();
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(this.color);
        d.fillCircle((int) Math.round(this.center.getX()), (int) Math.round(this.center.getY()), (int) Math.round(this.getRadius()));
    }
}
