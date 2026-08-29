package geometrical_shapes;
import java.util.Random;
import java.awt.Color;

public class Point implements Drawable {
    public int x;
    public int y;

    Point(int width, int height) {
        Random random = new Random();
        this.x = random.nextInt(width + 1);
        this.y = random.nextInt(height + 1);
    }

    public void draw(Displayable displayable) {
        displayable.display(this.x, this.y, getColor());

    };

    public void draw(Displayable displayable, Color C) {
        displayable.display(this.x, this.y, C);

    };

    public Color getColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    };
}