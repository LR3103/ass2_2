public interface IFrameObject extends IUpdateable, ICollidable, IMovable, IDrawable {
    void setParentFrame(IFrame frame);
    void validateInsideFrame(IFrame frame);
}
