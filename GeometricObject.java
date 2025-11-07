import javafx.scene.paint.Color;

/**
 * The parent class for Circle and Rectangle.
 *
 * @author Sam Scott
 */
public abstract class GeometricObject implements Drawable {

    private double x, y;
    private Color fillColor;

    public GeometricObject(double x, double y, Color fillColor) {
        if (x < 0 || x > 750) {
            throw new IllegalArgumentException("X-position is out of range (0–750)");
        }
        if (y < 0 || y > 460) {
            throw new IllegalArgumentException("Y-position is out of range (0–460)");
        }
        if (fillColor == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.x = x;
        this.y = y;
        this.fillColor = fillColor;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Color getFillColor() {
        return fillColor;
    }
}
