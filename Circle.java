import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * The Circle class
 */
public class Circle extends GeometricObject {

    private double radius;

    /**
     *
     * @param x position of x
     * @param y position of y
     * @param fillColor the color of the whole circle
     * @param radius for the circle
     */
    public Circle(double x, double y, Color fillColor, double radius) {
        super(x, y, fillColor);
        if (radius <= 0 || radius > 50) {
            throw new IllegalArgumentException("Radius must be between 1 and 50");
        }
        this.radius = radius;
    }

    /**
     * draw method for circle
     * @param gc an object type of GraphicsContext
     */
    public void draw(GraphicsContext gc) {
        gc.setFill(getFillColor());
        gc.fillOval(getX() - radius, getY() - radius, radius * 2, radius * 2);
    }
}
