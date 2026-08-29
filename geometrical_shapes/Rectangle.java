package geometrical_shapes;
import java.awt.Color;


public class Rectangle implements Drawable {
    private Point topLeft;
    private Point bottomRight;
    private Color color;

    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
        this.color = Color.YELLOW;
    }

    public Rectangle(Point topLeft, Point bottomRight, Color color) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
        this.color = color;
    }

    @Override
    public Color getColor() {
        return color;
    }

    private static Point at(int x, int y) {
        Point p = new Point(0, 0);
        p.x = x;
        p.y = y;
        return p;
    }

    @Override
    public void draw(Displayable displayable) {
        Point topRight = at(bottomRight.x, topLeft.y);
        Point bottomLeft = at(topLeft.x, bottomRight.y);

        new Line(at(topLeft.x, topLeft.y), at(topRight.x, topRight.y)).draw(displayable);
        new Line(at(topRight.x, topRight.y), at(bottomRight.x, bottomRight.y)).draw(displayable);
        new Line(at(bottomRight.x, bottomRight.y), at(bottomLeft.x, bottomLeft.y)).draw(displayable);
        new Line(at(bottomLeft.x, bottomLeft.y), at(topLeft.x, topLeft.y)).draw(displayable);
    }

    @Override
    public String toString() {
        return "Rectangle(" + topLeft + ", " + bottomRight + ")";
    }
}