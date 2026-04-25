import java.util.ArrayList;
import java.util.List;

public abstract class AbstractFrameObject implements IFrameObject {
    protected IFrame parentFrame;
    protected Velocity velocity;
    protected List<ICollidable> additionalColliders;

    public AbstractFrameObject() {
        this.parentFrame = null;
        this.velocity = new Velocity(0, 0); // Default velocity
        this.additionalColliders = new ArrayList<>();
    }

    @Override
    public void setParentFrame(IFrame frame) {
        this.parentFrame = frame;
    }

    public void setVelocity(Velocity v) {
        this.velocity = v;
    }

    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    public Velocity getVelocity() {
        return new Velocity(this.velocity);
    }

    public void addAdditionalCollider(ICollidable collider) {
        if (collider != null && !this.additionalColliders.contains(collider)) {
            this.additionalColliders.add(collider);
        }
    }

    public void removeAdditionalCollider(ICollidable collider) {
        this.additionalColliders.remove(collider);
    }

    public List<ICollidable> getAdditionalColliders() {
        return new ArrayList<>(this.additionalColliders); // Return copy to prevent external modification
    }

    // Default implementation using velocity
    @Override
    public void moveOneStep() {
        // Will be implemented properly by concrete objects
    }
    
    @Override
    public boolean isCollidesWith(AbstractFrameObject other) {
        return false; //not defined in our project
    }

    @Override
    public void onCollideWith(AbstractFrameObject other) {
        //not defined in our project
    }

    @Override
    public boolean isCollidesWith(ICollidable other) {
        return other.isCollidesWith(this);
    }

    @Override
    public void onCollideWith(ICollidable other) {
        other.onCollideWith(this);
    }

}
