package geometrical_shapes;

import java.awt.Color;
import java.util.Random;

public class Triangle implements Drawable {

    private Point a;
    private Point b;
    private Point c;
    private Color color;

    public Triangle(Point a, Point b, Point c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.color = randomColor();
    }

    public Triangle(Point a, Point b, Point c, Color color) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.color = color;
    }

    @Override
    public Color getColor() {

        return this.color;

    }

    private Color randomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    @Override
    public void draw(Displayable displayable) {
        new Line(a, b).draw(displayable, color);
        new Line(b, c).draw(displayable, color);
        new Line(a, c).draw(displayable, color);

    }

}
