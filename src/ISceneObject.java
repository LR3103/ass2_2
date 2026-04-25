public interface ISceneObject extends IUpdateable, IDrawable {
    BoundingBox getBBox();
    void setBBox(BoundingBox bbox);
    int getHeightIndex();
    void setHeightIndex(int index);
}
