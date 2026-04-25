import biuoop.DrawSurface;
import java.util.ArrayList;
import java.util.Comparator;
import biuoop.GUI;

public class Scene implements IScene {
    private ArrayList<ISceneObject> sceneObjects;
    private int visibleIndex;
    private int width;
    private int height;

    public Scene(int width, int height) {
        this.sceneObjects = new ArrayList<>();
        this.visibleIndex = 0;
        this.width = width;
        this.height = height;
    }

    @Override
    public void addSceneObject(ISceneObject obj) {
        obj.setHeightIndex(this.visibleIndex);
        this.visibleIndex++;
        this.sceneObjects.add(obj);
        this.sceneObjects.sort(Comparator.comparingInt(ISceneObject::getHeightIndex));
    }

    @Override
    public void drawOn(DrawSurface d) {
        for (ISceneObject obj : this.sceneObjects) {
            obj.drawOn(d);
        }
    }

    @Override
    public void update() {
        for (ISceneObject obj : this.sceneObjects) {
            obj.update();
        }
    }

    @Override
    public void drawAnimation(){
        GUI gui = new GUI("title",this.width,this.height);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        java.util.Random rand = new java.util.Random();
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            this.drawOn(d);
            this.update();
            gui.show(d);
            sleeper.sleepFor(50);  // wait for 50 milliseconds.
        }
    }
}
