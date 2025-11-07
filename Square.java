import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * The Square class
 */
public class Square extends GeometricObject {

    private double size;

    /**
     *
     * constructor for square class
     * @param x position of x
     * @param y position of y
     * @param fillColor the color of the whole square
     * @param radius get it as size
     */
    public Square(double x, double y, Color fillColor, double radius) {
        super(x, y, fillColor);
        if (radius <= 0 || radius > 50) {
            throw new IllegalArgumentException("Size must be between 1 and 50");
        }
        this.size = radius;
    }

    /**
     * draw method for drawing the square based on x, y,size
     * @param gc an object type of GraphicsContext
     */
    public void draw(GraphicsContext gc) {
        gc.setFill(getFillColor());
        gc.fillRect(getX() - size, getY() - size, size * 2, size * 2);
    }
}
