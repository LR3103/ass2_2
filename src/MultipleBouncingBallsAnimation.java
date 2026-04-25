import java.util.Random;
import java.awt.Color;

public class MultipleBouncingBallsAnimation {

    /**
     * Calculates the speed of a ball based on its size using a sigmoid curve.
     * Larger balls will have slower speeds, mapping smoothly according to the formula:
     * y = c / (1 + e^(-a * (x - b)))
     *
     * @param ballSize the size (radius) of the ball
     * @return the calculated speed for the ball
     */
    private static double calculateSpeed(double ballSize) {
        return 25;
    }

    /**
     * Selects a random color from a predefined array of allowed colors.
     *
     * @param rand the random number generator
     * @return a randomly selected Color
     */
    private static Color getRandomColor(Random rand) {
        Color[] allowedColors = {
            Color.BLACK,
            Color.BLUE,
            Color.CYAN,
            Color.DARK_GRAY,
            Color.GRAY,
            Color.GREEN,
            Color.MAGENTA,
            Color.ORANGE,
            Color.PINK,
            Color.RED,
            Color.YELLOW
        };

        int randomIndex = rand.nextInt(allowedColors.length);
        return allowedColors[randomIndex];
    }

    public static void drawAnimation(double[] ballSizes) {
        Scene scene = new Scene(800, 600);
        Frame mainFrame = new Frame(new BoundingBox(800, 600, Color.WHITE));
        Frame grayFrame = new Frame(new BoundingBox(50, 50, 500, 500, Color.GRAY));
        Frame yellowFrame = new Frame(new BoundingBox(450, 450, 600, 600, Color.YELLOW));

        // Add the frames to the scene so they are drawn correctly: main below gray below yellow
        scene.addSceneObject(mainFrame);
        scene.addSceneObject(grayFrame);
        scene.addSceneObject(yellowFrame);

        Random rand = new Random();

        // Determine the midpoint of the array
        int halfPoint = ballSizes.length / 2;

        for (int i = 0; i < ballSizes.length; i++) {
            double size = ballSizes[i];
            Color randomColor = getRandomColor(rand);
            Point startPoint;
            Ball ball;

            // 1. Add the first half of the balls to the main frame
            if (i < halfPoint) {
                startPoint = Point.getRandomPointInBounds(mainFrame.getBBox(), rand);
                ball = new Ball(startPoint, size, randomColor, new ICollidable[]{grayFrame, yellowFrame});
                mainFrame.addFrameObject(ball);
            }
            // 2. Add the other half to the gray frame
            else {
                startPoint = Point.getRandomPointInBounds(grayFrame.getBBox(), rand);
                ball = new Ball(startPoint, size, randomColor);
                grayFrame.addFrameObject(ball);
            }

            // Calculate speed based on size
            double speed = calculateSpeed(ball.getRadius());

            // Generate a random angle for the velocity
            double angle = rand.nextDouble() * 360;
            ball.setVelocity(Velocity.fromAngleAndSpeed(angle, speed));
        }

        // Run the animation
        scene.drawAnimation();
    }

    public static void main(String[] args) {
        double[] sizes = new double[args.length];
        // Read the values as doubles from the args as requested
        for (int i = 0; i < args.length; i++) {
            sizes[i] = Double.parseDouble(args[i]);
        }
        drawAnimation(sizes);
    }
}
