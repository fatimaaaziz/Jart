package geometrical_shapes;

import java.awt.Color;
import java.util.Random;

public class Line implements Drawable {

    Point p1;
    Point p2;
    private Color color;

    Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.color = randomColor();
    }

    public static Line random(int width, int height) {
        Point p1 = Point.random(width, height);
        Point p2 = Point.random(width, height);
        while (p1.x == p2.x && p1.y == p2.y) {
            p2 = Point.random(width, height);
        }
        return new Line(p1, p2);
    }

    @Override
    public void draw(Displayable displayable) {
        int dx = Math.abs(this.p1.x - this.p2.x);
        int dy = Math.abs(this.p1.y - this.p2.y);

        int sx = this.p1.x < this.p2.x ? 1 : -1;
        int sy = this.p1.y < this.p2.y ? 1 : -1;
        Point p1copy = new Point(this.p1.x, this.p1.y);
        Point p2copy = new Point(this.p2.x, this.p2.y);
        int err = dx - dy;

        while (true) {

            p1copy.draw(displayable, color);

            // We reached the destination
            if (p1copy.x == p2copy.x && p1copy.y == p2copy.y) {
                break;
            }

            int e2 = 2 * err;

            if (e2 > -dy) {
                err -= dy;
                p1copy.x += sx;
            }

            if (e2 < dx) {
                err += dx;
                p1copy.y += sy;
            }
        }

    }

    ;
    public void draw(Displayable displayable, Color c) {
        int dx = Math.abs(this.p1.x - this.p2.x);
        int dy = Math.abs(this.p1.y - this.p2.y);

        int sx = this.p1.x < this.p2.x ? 1 : -1;
        int sy = this.p1.y < this.p2.y ? 1 : -1;
        Point p1copy = new Point(this.p1.x, this.p1.y);
        Point p2copy = new Point(this.p2.x, this.p2.y);
        int err = dx - dy;

        while (true) {

            p1copy.draw(displayable, c);

            // We reached the destination
            if (p1copy.x == p2copy.x && p1copy.y == p2copy.y) {
                break;
            }

            int e2 = 2 * err;

            if (e2 > -dy) {
                err -= dy;
                p1copy.x += sx;
            }

            if (e2 < dx) {
                err += dx;
                p1copy.y += sy;
            }
        }

    }

    ;
    
@Override
    public Color getColor() {

        return this.color;

    }

    private  Color randomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

}
