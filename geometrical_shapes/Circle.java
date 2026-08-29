package geometrical_shapes;

import java.awt.Color;
import java.util.Random;

public class Circle implements Drawable {
    private Point center;
    private int radius;
    private Color color;

    public Circle(Point center, int radius) {
        this.center = center;
        this.radius = radius;
        this.color = randomColor();
    }

    public static Circle random(int width, int height) {
        Random random = new Random();
        Point center = Point.random(width, height);
        int maxRadius = Math.max(1, Math.min(width, height) / 4);
        int radius = random.nextInt(maxRadius) + 1;
        return new Circle(center, radius);
    }

    @Override
    public void draw(Displayable displayable) {
        int x = 0;
        int y = radius;
        int d = 3 - 2 * radius;
        drawCirclePoints(displayable, center.x, center.y, x, y, color);
        while (y >= x) {
            x++;
            if (d > 0) {
                y--;
                d = d + 4 * (x - y) + 10;
            } else {
                d = d + 4 * x + 6;
            }
            drawCirclePoints(displayable, center.x, center.y, x, y, color);
        }
    }

    private void drawCirclePoints(Displayable displayable, int xc, int yc, int x, int y, Color c) {
        displayable.display(xc + x, yc + y, c);
        displayable.display(xc - x, yc + y, c);
        displayable.display(xc + x, yc - y, c);
        displayable.display(xc - x, yc - y, c);
        displayable.display(xc + y, yc + x, c);
        displayable.display(xc - y, yc + x, c);
        displayable.display(xc + y, yc - x, c);
        displayable.display(xc - y, yc - x, c);
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    private Color randomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }
}
