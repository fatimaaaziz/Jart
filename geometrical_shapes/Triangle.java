package geometrical_shapes;
import java.awt.Color;

public class Triangle implements Drawable {
    private Point a;
    private Point b;
    private Point c;
    private Color color;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.color = Color.GREEN;
    }

    public Triangle(Point a, Point b, Point c, Color color) {
        this.a = a;
        this.b = b;
        this.c = c;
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
        new Line(at(a.x, a.y), at(b.x, b.y)).draw(displayable);
        new Line(at(b.x, b.y), at(c.x, c.y)).draw(displayable);
        new Line(at(c.x, c.y), at(a.x, a.y)).draw(displayable);
    }

    @Override
    public String toString() {
        return "Triangle(" + a + ", " + b + ", " + c + ")";
    }
}