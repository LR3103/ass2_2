public interface ICollidable {
    boolean isCollidesWith(ICollidable other);
    void onCollideWith(ICollidable other);

    boolean isCollidesWith(IFrame other);
    void onCollideWith(IFrame other);

    boolean isCollidesWith(AbstractFrameObject other);
    void onCollideWith(AbstractFrameObject other);
    Point getCenterPoint();
    BoundingBox getBBox();
}
