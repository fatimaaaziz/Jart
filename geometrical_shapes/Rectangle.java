package geometrical_shapes;

import java.awt.Color;
import java.util.Random;

public class Rectangle implements Drawable {

    private Point topLeft;
    private Point bottomRight;
    private Color color;

    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
        this.color = randomColor();
    }

    public Rectangle(Point topLeft, Point bottomRight, Color color) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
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
        Point topRight = new Point(bottomRight.x, topLeft.y);
        Point bottomLeft = new Point(topLeft.x, bottomRight.y);

        new Line(topLeft, topRight).draw(displayable, color);
        new Line(topRight, bottomRight).draw(displayable, color);
        new Line(bottomRight, bottomLeft).draw(displayable, color);
        new Line(bottomLeft, topLeft).draw(displayable, color);
    }

}
