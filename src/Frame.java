import biuoop.DrawSurface;
import java.util.ArrayList;

public class Frame implements IFrame {
    private BoundingBox bbox;
    private int heightIndex;
    private ArrayList<IFrameObject> frameObjects;

    public Frame(BoundingBox bbox) {
        this.bbox = bbox;
        this.frameObjects = new ArrayList<>();
    }

    @Override
    public void addFrameObject(IFrameObject obj) {
        obj.validateInsideFrame(this);
        obj.setParentFrame(this);
        this.frameObjects.add(obj);
    }

    @Override
    public BoundingBox getBBox() {
        return this.bbox;
    }

    @Override
    public void setBBox(BoundingBox bbox) {
        this.bbox = bbox;
    }

    @Override
    public int getHeightIndex() {
        return this.heightIndex;
    }

    @Override
    public void setHeightIndex(int index) {
        this.heightIndex = index;
    }

    @Override
    public boolean isCollidesWith(ICollidable other) {
        // TODO: Implement this method
        return false;
    }

    @Override
    public void onCollideWith(ICollidable other) {
        // TODO: Implement this method
    }

    // Barebone type-specific collision methods
    @Override
    public boolean isCollidesWith(IFrame other) {
        return false; //Frame do not collid with Frames
    }

    @Override
    public void onCollideWith(IFrame other) {
        //Frame do not collid with Frames
    }

    @Override
    public boolean isCollidesWith(AbstractFrameObject other) {
        //since we move the object the collision logic should be in the object
        return other.isCollidesWith(this);
    }

    @Override
    public void onCollideWith(AbstractFrameObject other) {
        //since we move the object the collision logic should be in the object
        other.onCollideWith(this);
    }

    @Override
    public void drawOn(DrawSurface d) {
        if (this.bbox != null) {
            this.bbox.drawOn(d);
        }
        for (IFrameObject obj : this.frameObjects) {
            obj.drawOn(d);
        }
    }

    @Override
    public Point getCenterPoint(){
        return new Point(this.bbox.getCenter());
    }

    @Override
    public void update() {
        for (IFrameObject obj : this.frameObjects) {
            obj.update();
        }
    }
}
