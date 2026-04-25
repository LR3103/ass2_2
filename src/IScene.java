public interface IScene extends IDrawable, IUpdateable {
    void addSceneObject(ISceneObject obj);
    void drawAnimation();
}
