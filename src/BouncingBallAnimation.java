import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import java.awt.Color;

public class BouncingBallAnimation {

    /**
     * Draws an animation of a bouncing ball.
     *
     * @param start the starting point of the ball
     * @param dx    the velocity on the x-axis
     * @param dy    the velocity on the y-axis
     */
    public static void drawAnimation(Point start, double dx, double dy) {
        Scene scene = new Scene(800, 600);

        //creat a white frame to contain the ball and add it to the scene
        Frame frame = new Frame(new BoundingBox(800, 600, Color.WHITE));
        scene.addSceneObject(frame);

        //create ball
        Ball ball = new Ball(start, 100, Color.GREEN);
        ball.setVelocity(dx, dy);
        //add the ball as a FrameObject
        frame.addFrameObject(ball);

        //run Animation
        scene.drawAnimation();
    }

    public static void main(String[] args)
    {
        if (args.length != 4) {
            System.out.println("Usage: java BouncingBallAnimation <x> <y> <dx> <dy>");
            return;
        }
        
        try {
            // Parse the 4 numbers from command line as doubles
            double x = Double.parseDouble(args[0]);
            double y = Double.parseDouble(args[1]);
            double dx = Double.parseDouble(args[2]);
            double dy = Double.parseDouble(args[3]);
            Point start = new Point(x, y);
            // Invoke the drawAnimation method
            drawAnimation(start, dx, dy);
        } catch (NumberFormatException e) {
            System.out.println("Error: Please provide valid numbers for <x> <y> <dx> <dy>.");
        }
    }
}
